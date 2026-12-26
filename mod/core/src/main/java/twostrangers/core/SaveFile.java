package twostrangers.core;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.zip.CRC32;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/** One world in one file: a short header, then the sim's own JSON, compressed. A new save is written beside the old one, checked in, and only then takes its place; the one before stays as world.bak. */
final class SaveFile {
	static final String NAME = "world.strangers", BACKUP = "world.bak", TEMP = "world.tmp";
	private static final long MAGIC = 0x54574F5354524E47L; // TWOSTRNG
	private static final int FORMAT = 1, MAX_LENGTH = 1 << 26; // 64 MiB ceiling
	record Data(String json, int seed, int months, int people, Path from, String trouble, boolean fromBackup) {}

	static boolean exists(Path folder) { return Files.isRegularFile(folder.resolve(NAME)) || Files.isRegularFile(folder.resolve(BACKUP)); }

	static byte[] pack(String json, int seed, int months, int people) throws IOException {
		byte[] raw = json.getBytes(StandardCharsets.UTF_8);
		CRC32 crc = new CRC32();
		crc.update(raw);
		ByteArrayOutputStream bytes = new ByteArrayOutputStream(raw.length / 4 + 64);
		DataOutputStream head = new DataOutputStream(bytes);
		head.writeLong(MAGIC); head.writeInt(FORMAT); head.writeInt(seed); head.writeInt(months); head.writeInt(people); head.writeInt(raw.length); head.writeLong(crc.getValue());
		try (OutputStream z = new GZIPOutputStream(head, 1 << 16)) { z.write(raw); }
		return bytes.toByteArray();
	}

	static void write(Path folder, byte[] packed) throws IOException { write(folder, packed, false); }
	static void write(Path folder, byte[] packed, boolean keepBackup) throws IOException {
		Files.createDirectories(folder);
		Path now = folder.resolve(NAME), old = folder.resolve(BACKUP), tmp = folder.resolve(TEMP);
		try (FileChannel f = FileChannel.open(tmp, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE)) {
			ByteBuffer b = ByteBuffer.wrap(packed);
			while (b.hasRemaining()) f.write(b);
			f.force(true);
		}
		if (!keepBackup && Files.exists(now)) move(now, old);
		move(tmp, now);
	}
	private static void move(Path a, Path b) throws IOException {
		try { Files.move(a, b, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING); }
		catch (AtomicMoveNotSupportedException e) { Files.move(a, b, StandardCopyOption.REPLACE_EXISTING); }
	}

	/** The newest save that is whole. trouble says so when that was not the newest file. */
	static Data read(Path folder) throws IOException {
		IOException first = null;
		for (String n : new String[] { NAME, BACKUP }) {
			Path p = folder.resolve(n);
			if (!Files.isRegularFile(p)) continue;
			try {
				Data d = open(p);
				boolean bak = first != null || n.equals(BACKUP);
				return first == null ? new Data(d.json, d.seed, d.months, d.people, p, null, bak) : new Data(d.json, d.seed, d.months, d.people, p, "The newest save could not be read (" + first.getMessage() + "), so the one before it was opened: year " + (d.months / 12 + 1) + ".", true);
			}
			catch (Newer e) { throw e; }
			catch (IOException | RuntimeException | OutOfMemoryError e) { if (first == null) first = new IOException(e.getMessage() == null ? e.toString() : e.getMessage(), e); }
		}
		throw first != null ? new IOException("This world's history cannot be read: " + first.getMessage(), first) : new IOException("There is no history in " + folder);
	}
	/** Open world.bak directly when world.strangers had valid GZIP/CRC but corrupt JSON inside. */
	static Data readBackup(Path folder, String why) throws IOException {
		Path p = folder.resolve(BACKUP);
		if (!Files.isRegularFile(p)) throw new IOException("No backup save is available.");
		Data d = open(p);
		return new Data(d.json, d.seed, d.months, d.people, p, "The newest save could not be read (" + why + "), so the one before it was opened: year " + (d.months / 12 + 1) + ".", true);
	}
	private static final class Newer extends IOException { Newer(String m) { super(m); } }
	private static Data open(Path p) throws IOException {
		try (DataInputStream in = new DataInputStream(new BufferedInputStream(Files.newInputStream(p)))) {
			if (in.readLong() != MAGIC) throw new IOException("not a Two Strangers save");
			int format = in.readInt();
			if (format <= 0) throw new IOException("damaged header");
			if (format > FORMAT) throw new Newer("This world was saved by a newer version of the mod.");
			int seed = in.readInt(), months = in.readInt(), people = in.readInt(), length = in.readInt();
			long sum = in.readLong();
			if (length < 2 || length > MAX_LENGTH) throw new IOException("damaged header");
			ByteArrayOutputStream out = new ByteArrayOutputStream(Math.min(length, 65536));
			byte[] buf = new byte[8192];
			int total = 0;
			try (GZIPInputStream z = new GZIPInputStream(in, 1 << 16)) {
				for (int n; (n = z.read(buf)) >= 0; ) {
					total += n;
					if (total > length) throw new IOException("damaged contents");
					out.write(buf, 0, n);
				}
			}
			if (total != length) throw new IOException("damaged contents");
			byte[] raw = out.toByteArray();
			CRC32 crc = new CRC32();
			crc.update(raw);
			if (crc.getValue() != sum) throw new IOException("damaged contents");
			return new Data(new String(raw, StandardCharsets.UTF_8), seed, months, people, p, null, false);
		}
	}
}

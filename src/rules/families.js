/* families.js: what is handed down. Grudges, marks left by childhood, surnames, people presumed lost, and unfinished business.

   DATA (all plain JSON, saved with the world)
   p.fm   family id (the id of the person the line started with)      p.gn  how many generations down that line, 0 for the first
   p.sn   surname, if the family has earned one (p.n never changes; Sim.mod('families').full(p) gives both)
   p.mark { k: 'hoarder', c: 'hunger', e: event id, y: year, g: generation id or 0 }      one per person, for life
   p.pr   { g: goal key, n: generations it has been handed down, f: id and fn: name of the first to promise, by: id of the parent who passed it on, y: year it began, e: first event, l: latest event, ok: year kept }
   p.wait month before which someone whose partner vanished will not marry again      p.away [year left, year back]
   S.families.names[fm] { n: 'Fortysheep', y, p: ancestor id, pn: ancestor's name, why: 'counted forty sheep and lost all of them', from: older family id or 0, t: town id, q: pattern }
   S.families.grudges [{ id, a, b: family ids, an, bn: the two who began it, ai, bi: their ids, t: town id, y, was: what it was really about, cause: what is said now, old: [earlier versions], tellings, strength 0..100, e: first event, l: latest event }]
   S.families.gens [{ id, n: 'the Dry Years children', c: 'drought', k: mark, y, t: town id, e: event id, num: children marked, run: [town ids they have led] }]
   S.families.away [{ p: the whole person, y, m, t: town id, sp: partner id, e: event id, back: month they walk in, or 0 }]   (they also have a normal S.dead entry with away: 1, so names and pages work)
   S.families.past  counts of everything, for reports.        t.mk { hoarder: 0.2, ... } share of grown-ups with each mark
   EVENTS (ty): grudge, retold, peace, generation, marked, surname, branch, vanished, returned, givenup, promise, promisekept, plenty
   MAP: nothing new on the ground. Sim.on gets 'away' { p } and 'return' { p } so a walking figure can be removed or added. */
{ const Sim = typeof module !== 'undefined' ? require('./sim.js') : window.Sim;

const NUM = ['No', 'One', 'Two', 'Three', 'Four', 'Five', 'Six', 'Seven', 'Eight', 'Nine', 'Ten', 'Eleven', 'Twelve', 'Thirteen', 'Fourteen', 'Fifteen', 'Sixteen', 'Seventeen', 'Eighteen', 'Nineteen', 'Twenty'];

/* ---------- surnames: [what the biography line looks like, how odd it is, names it can give] ---------- */
const NAMES = [
  [/^began to preach|^first spoke of|^split from/, 6, ['Longsermon', 'Candlewinter', 'Louderprayer', 'Skysaidso', 'Toldyouso', 'Candlesagain', 'Halfthecandles', 'Newrule']],
  [/forty sheep/, 10, ['Fortysheep', 'Countagain', 'Sheepless', 'Thirtyninesheep', 'Dozedoff']],
  [/blue sheep/, 10, ['Bluesheep', 'Bluehands', 'Nocomment']],
  [/pumpkin/, 10, ['Pumpkindoor', 'Bigpumpkin', 'Movethedoor', 'Widedoor']],
  [/beetroot/, 9, ['Oddbeetroot', 'Beetrootson', 'Beetface', 'Proudbeet']],
  [/fish as long/, 10, ['Longfish', 'Fishforaweek', 'Boatfish', 'Fishstory']],
  [/bucket of fish/, 9, ['Fishbucket', 'Badbargain', 'Onebucket']],
  [/cactus/, 9, ['Boughtacactus', 'Cactuspot', 'Pricklepurse']],
  [/friends with some bees/, 10, ['Beefriend', 'Runfrombees', 'Honeyboots', 'Beesagain']],
  [/horse/, 8, ['Slowhorse', 'Horsewilling', 'Falloff', 'Backwardsaddle']],
  [/on a pig/, 10, ['Pigrider', 'Fastpig', 'Firstpig']],
  [/parrot/, 9, ['Loudparrot', 'Oneword', 'Parrotson']],
  [/hissed at/, 9, ['Noeyebrows', 'Shedless', 'Hissbehind', 'Browless']],
  [/arrows in the shutters/, 8, ['Moretorches', 'Arrowshutter', 'Rattlenight']],
  [/tall thin figure/, 9, ['Dontlook', 'Lostmydirt', 'Lookedaway', 'Tallvisitor']],
  [/cave/, 7, ['Cavecow', 'Longrope', 'Fellin', 'Downhole']],
  [/diamonds/, 7, ['Dugdown', 'Shinypocket', 'Straightdown']],
  [/tune on a hollow log/, 9, ['Logdrum', 'Hollowlog', 'Sametune', 'Hummedit']],
  [/song about them/, 8, ['Pleasestop', 'Unsung', 'Secondverse']],
  [/snowball/, 9, ['Snowballer', 'Coldaim', 'Notinchargeagain']],
  [/ball and no rules/, 9, ['Norules', 'Kickabout', 'Lostball']],
  [/made a speech/, 8, ['Longspeech', 'Andanotherthing', 'Speechtwice']],
  [/law carved/, 7, ['Carvedit', 'Rocklaw', 'Tiedgoat']],
  [/roof .*next valley/, 9, ['Roofgone', 'Lostroof', 'Chaseroof', 'Openroof']],
  [/lantern fire/, 8, ['Badlantern', 'Wasntme', 'Bringbuckets', 'Smokycoat']],
  [/drew a map/, 8, ['Wrongmap', 'Upsidemap', 'Leftatthehill']],
  [/^gave the world bread/, 9, ['Firstloaf', 'Warmbread', 'Burntcrust']], [/^gave the world the bed/, 9, ['Uptilnoon', 'Featherbed', 'Stayedinbed']],
  [/^gave the world writing/, 9, ['Eggdebt', 'Wroteitdown', 'Inkthumb']], [/^gave the world the sail/, 9, ['Bedsheetsail', 'Homebydinner', 'Goodwind']],
  [/^gave the world the bell/, 9, ['Noonish', 'Ringtwice', 'Bellearly']], [/^gave the world the railway/, 9, ['Screamingcart', 'Twobars', 'Nobrakes']],
  [/^gave the world windows/, 9, ['Birdwindow', 'Seethrough', 'Smudgedglass']], [/^gave the world school/, 9, ['Closetheschool', 'Sitdown', 'Chalkelbow']],
  [/^gave the world glowing/, 9, ['Glowpick', 'Bookwobble', 'Oddletters']], [/^gave the world potions/, 9, ['Untilthursday', 'Pinkbottle', 'Cantseeme']],
  [/^gave the world the automatic/, 9, ['Doorshut', 'Mindthedoor', 'Selfdoor']], [/^gave the world the clock/, 9, ['Alwayslate', 'Tickingcoat', 'Quarterpast']],
  [/^gave the world the beacon/, 9, ['Thiswayhome', 'Brightroof', 'Lightleft']], [/^gave the world wings/, 9, ['Offtheroof', 'Landedbadly', 'Anhourup']],
  [/^gave the world a dragon/, 10, ['Largeegg', 'Dontaskegg', 'Dragonegg']],
  [/one of the first two/, 9, ['Firsthere', 'Emptyshore', 'Beforeanyone', 'Oldestdoor']], [/first child born/, 9, ['Firstcradle', 'Firstbawl', 'Onlychild']],
  [/first \w+ tools/, 8, ['Firsthammer', 'Betterspade', 'Newedge', 'Tookallnight', 'Mindthatblade']],
  [/wolf den/, 9, ['Wolfpup', 'Ninewolves', 'Greypaw', 'Wolfathome', 'Satverystill']],
  [/long-nosed/, 9, ['Longnose', 'Greenstone', 'Dearbread', 'Stareback', 'Wheatswap']],
  [/black gate/, 9, ['Hummingate', 'Threwitback', 'Wontsay', 'Longwayhome']],
  [/giant mushroom/, 9, ['Mushroomsoup', 'Overslept', 'Redcow', 'Undermushroom']],
  [/old temple/, 9, ['Otherdoor', 'Sandwichleft', 'Torchout', 'Emptyhall']],
  [/got lost for four days/, 10, ['Fourdaycat', 'Asleepinthehay', 'Wanderedoff', 'Whosecat']],
  [/oldest person/, 9, ['Stillhere', 'Wantedagoat', 'Givenachair', 'Oneofusleft']],
  [/edge of the map/, 10, ['Nosea', 'Backforthefuneral', 'Seadoesntstop', 'Edgeofmap']],
  [/wrote the history/, 9, ['Mostlygoats', 'Hardlytrue', 'Longbook', 'Chapterone']],
  [/presumed lost/, 10, ['Notdead', 'Walkedbackin', 'Latefordinner', 'Longwalk', 'Whosthatthen']],
  [/seen together|ended the quarrel/, 9, ['Bothsides', 'Oneweddingtwocakes', 'Madeitup']],
  [/fished .* out of/, 9, ['Goodrope', 'Pulledout', 'Wetsleeves', 'Heldon']],
  [/fell out with .* over (a|some|the|whose) (\w+)/, 8, m => { const o = ['Neversorry', 'Crossarms', 'Samehedge', 'Theirfault', 'Stillcross', 'Lastword'], w = m.input.split(' over ').pop(); for (const [k, n] of [['goat', 'Notmygoat'], ['fence', 'Fencewrong'], ['axe', 'Borrowedaxe'], ['haircut', 'Badhaircut'], ['boat', 'Whoseboat'], ['beetroot', 'Beetrootwar'], ['hen', 'Missinghen'], ['hat', 'Whosehat'], ['turn', 'Myturn'], ['ladder', 'Ladderback'], ['dog', 'Loosedog'], ['song', 'Offkey'], ['cheese', 'Coldcheese'], ['hedge', 'Hedgehigh'], ['soup', 'Saltysoup']]) if (w.includes(k)) return [n]; return o; }],
  [/fence/, 6, ['Crookedfence', 'Overthefence']], [/goat/, 7, ['Goatson', 'Loosegoat', 'Manygoats', 'Goatknowsbest', 'Eatenbygoat']],
  [/\bhen\b|chicken/, 7, ['Missinghen', 'Hencounter', 'Louderhen']], [/\bcat\b/, 7, ['Elevencats', 'Catwillstay', 'Catschair']], [/\bcow\b/, 6, ['Cowfellow', 'Patientcow', 'Cowinlaw']],
  [/\bmood|locked themsel/, 9, ['Lockeddoor', 'Dontknock', 'Oddtuesday', 'Mutterwell', 'Nosleep']], [/\bsecret|\bplot/, 7, ['Whispergate', 'Heardnothing', 'Behindthebarn']],
  [/\bhat\b/, 7, ['Badhat', 'Borrowedhat']], [/bridge/, 6, ['Halfbridge', 'Shortbridge']], [/storm/, 6, ['Stormcoat', 'Raindown']],
  [/was thrown out as leader/, 8, ['Oncemayor', 'Shownthedoor', 'Shortcrown', 'Lostthechair', 'Notlistening', 'Exchief', 'Askedtoleave', 'Briefly']],
  [/lost the job of (\w+).*no good/, 9, ['Bentsaw', 'Softrock', 'Tryagain', 'Wrongend', 'Burntnails', 'Toolswerewrong', 'Kindofleaning', 'Nearlystraight']],
  [/lost the job of (\w+) after falling out/, 7, ['Neverforgot', 'Saidtoomuch', 'Notaboutwork', 'Slammeddoor']],
  [/lost the job of (\w+) when/, 5, ['Wrongfriend', 'Badtiming', 'Wrongside', 'Lastin']],
  [/won another election, (\d+) votes to (\d+)/, 5, m => { const a = +m[1], b = +m[2], o = ['Againplease', 'Sameasbefore', 'Voteagain', 'Electme', 'Recount', 'Stillmayor', 'Nobodyelse']; if (Math.abs(a - b) === 1) o.unshift('Byonevote', 'Justabout'); if (b < 13 && b !== 1) o.unshift(NUM[b] + 'against'); return o; }],
  [/was elected mayor of .*, (\d+) votes to (\d+)/, 4, m => { const a = +m[1], b = +m[2], o = ['Longballot', 'Firmhandshake', 'Promisedbenches', 'Goodwave', 'Duckballot', 'Handsup', 'Countedtwice']; if (Math.abs(a - b) === 1) o.unshift('Byonevote', 'Bythatmuch'); if (a > 4 && a < 21) o.unshift(NUM[a] + 'votes'); return o; }],
  [/became chief/, 4, ['Bigchair', 'Bornlucky', 'Headoftable', 'Bestspoon', 'Heavyhat', 'Firstbowl', 'Askmyfather']], [/became elder/, 4, ['Longmeeting', 'Wisenod', 'Sleptthroughit', 'Greybeard', 'Backinmyday', 'Slowlythen']],
  [/people listen to|^led /, 3, ['Loudvoice', 'Goodpoint', 'Listenhere', 'Followme', 'Thisway', 'Ithinkso', 'Talkfirst', 'Standonabox']],
  [/^founded /, 6, ['Farenough', 'Stophere', 'Thiswilldo', 'Newdoor', 'Overthehill', 'Keptwalking', 'Firsttent', 'Niceview', 'Sorefeet', 'Overthere']],
  [/led the .* here|came with the boats/, 4, ['Offtheboat', 'Outofthefog', 'Wetboots', 'Manychickens', 'Seasick', 'Lastoffboat', 'Damptrunk', 'Rowhard']],
  [/from somewhere else/, 4, ['Fromelsewhere', 'Passingby', 'Onlyaskeddirections', 'Farwalker', 'Justvisiting', 'Oddaccent', 'Twobags', 'Stayedforsoup']],
  [/found \w+, the/, 7, ['Finderskeepers', 'Rustyfind', 'Muddyknees', 'Lookwhatifound']],
  [/made .* (hoe)$/, 5, ['Goodhoe', 'Fancyhoe', 'Straightrow', 'Hoeforshow']], [/made .* bell$/, 5, ['Loudbell', 'Crackedbell', 'Bongson', 'Bellinthenight']], [/made .* shovel$/, 5, ['Longshovel', 'Deepditch', 'Shovelhigh', 'Dirtyboots']],
  [/made .* pickaxe$/, 5, ['Sharppick', 'Pickofthelot', 'Chipstone', 'Swinghard']], [/made .* axe$/, 5, ['Bentaxe', 'Oneaxe', 'Mindyourtoes', 'Sharpish']], [/made .* lantern$/, 5, ['Lateglow', 'Lanternup', 'Whoputthatout', 'Dimlight']],
  [/house they always wanted|biggest house/, 5, ['Bighouse', 'Toomanystairs', 'Fourfloors', 'Onemorefloor', 'Highwindow', 'Blocksthesun', 'Tallchimney', 'Neighbourscough']],
  [/big family they wanted/, 5, ['Sevenbeds', 'Fullbench', 'Louddinner', 'Whoselittleone', 'Noquiet', 'Bigpot']],
  [/ocean/, 4, ['Seenthesea', 'Biggerthanexpected', 'Saltysocks', 'Shoreandback', 'Sandyshoes', 'Wetankles', 'Seawasthere', 'Lookedatwaves']],
  [/liked by nearly everyone/, 4, ['Welcomein', 'Goodneighbour', 'Comeforsupper', 'Kettleon', 'Everyonesfriend', 'Lendsanything', 'Easysmile', 'Waveshello']],
  [/built a brick/, 2, ['Crookedbrick', 'Brickonbrick', 'Redwall']], [/built a birch/, 2, ['Birchdoor', 'Paleplank', 'Whitepost']], [/built a cobble/, 2, ['Cobblestep', 'Coldfloor', 'Bumpywall']], [/built a oak|built an oak/, 2, ['Oakdoor', 'Creakystair', 'Oldplank']], [/built a sandstone/, 2, ['Sandyfloor', 'Yellowwall', 'Gritinsoup']], [/built a spruce/, 2, ['Darkdoor', 'Sprucegate', 'Pineneedle']],
  [/woodcutter/, 2, ['Splitlog', 'Tallstump', 'Onemoretree', 'Sawdust', 'Timberlate', 'Shortplank', 'Mossybark', 'Logpile']], [/miner/, 2, ['Lostlantern', 'Gravelpocket', 'Downagain', 'Stoneinboot', 'Mindyourhead', 'Dustyhat', 'Deeperstill', 'Darkthirty']],
  [/smith/, 3, ['Hothorseshoe', 'Singedapron', 'Bangbang', 'Warmhands', 'Hitharder', 'Bluntnail', 'Sparksleeve']], [/healer/, 3, ['Drinkthis', 'Itwontsting', 'Nettletea', 'Restadayor', 'Sayah', 'Bitterspoon', 'Twobandages']],
  [/teacher/, 3, ['Handsupplease', 'Chalkdust', 'Readitagain', 'Quietplease', 'Spelledwrong', 'Lateforclass']], [/builder/, 2, ['Leaningwall', 'Nearlylevel', 'Onemorenail', 'Ladderson', 'Measuretwice', 'Missingplank', 'Wetpaint']],
  [/trader/, 3, ['Halfprice', 'Heavypurse', 'Cartinmud', 'Twoforone', 'Squeakycart', 'Goodasnew', 'Nochange']], [/priest/, 3, ['Mumblewell', 'Coldcandle', 'Pleasekneel', 'Longsunday', 'Softbell', 'Droppedthebook']], [/guard/, 3, ['Whogoesthere', 'Sleptonwatch', 'Nightlamp', 'Leaningspear', 'Allquiet', 'Heardsomething']],
  [/lived to (\d+)/, 6, m => (+m[1] < 100 ? [['Eighty', 'Ninety'][+(+m[1] >= 90)] + 'something'] : ['Hundredcandles']).concat(['Stillstanding', 'Oneofthesedays', 'Toostubborn', 'Outlivedthedog', 'Slowstairs'])],
  [/^married /, 0, ['Latewedding', 'Secondcousin', 'Burntcake', 'Danceonce', 'Goodcatch', 'Lateharvest', 'Earlyfrost', 'Fullcupboard', 'Mendedsock', 'Muddylane', 'Coldporridge', 'Lentaladder', 'Rainyharvest', 'Emptybucket', 'Squeakygate', 'Halfaturnip', 'Oldwheelbarrow', 'Behindthepond']]];
const PUNFIT = /^(ass|tit|rap|cum|nig(?!ht)|fag|dik|kik|shit|pis|homo|slut|whor|coon)|shit|fuk|cunt|rape|penis|anus/i;

// The odd happenings name people but do not write in their biographies, so do it here: [sentence, biography line]
const DEEDS = [[/^(\S+) of .* counted the sheep/, 'counted forty sheep and lost all of them'], [/ (\S+) has blue hands/, 'was found near some blue sheep'], [/^(\S+) of .* grew a pumpkin/, 'grew a pumpkin too big for the door'], [/^(\S+) of .* grew a beetroot/, 'grew a famous beetroot'],
  [/^(\S+) of .* caught a fish as long/, 'caught a fish as long as a boat'], [/ (\S+) bought one bucket of fish/, 'bought a bucket of fish and regretted it'], [/sold (\S+) a cactus/, 'bought a cactus from a stranger'], [/^(\S+) of .* made friends with some bees/, 'made friends with some bees'],
  [/^(\S+) of .* learned to ride a horse/, 'learned to ride a horse, more or less'], [/won by a pig with (\S+) on it/, 'won a race on a pig'], [/^(\S+) of .* taught a parrot/, 'taught a parrot one word'], [/hissed behind (\S+) in/, 'was hissed at and lost a shed'], [/after dark\. (\S+) found arrows/, 'found arrows in the shutters'],
  [/left\. (\S+) would like it back/, 'was robbed of some dirt by a tall thin figure'], [/near .*\. (\S+) looked it in the eye/, 'looked a tall thin figure in the eye'], [/^(\S+) found a cave/, 'found a cave with no bottom'], [/ground near .*\. (\S+) went in after it/, 'followed a cow into a cave'], [/^(\S+) (?:of|followed).*diamonds/, 'dug up a pocketful of diamonds'],
  [/^(\S+) made up a tune on/, 'made up a tune on a hollow log'], [/has a song about (\S+) now/, 'had a song about them, and asked for it to stop'], [/snowballs\. (\S+) is not/, 'was banned from running the snowball match'], [/^(\S+) of .* invented a game/, 'invented a game with a ball and no rules'], [/feast\. (\S+) made a speech/, 'made a speech twice'],
  [/new law: .*\. (\S+) had it carved/, 'had a law carved on a rock'], [/half of .*\. (\S+)'s turned up/, 'lost a roof to the next valley'], [/got out, and (\S+) has some explaining/, 'started a small lantern fire'], [/^(\S+) drew a map/, 'drew a map of everything']];

/* ---------- causes of quarrels, and what they turn into ---------- */
const NEXT = {
  'a fence': ['a stolen fence', 'a fence put up at night'], 'a stolen fence': ['a stolen field'], 'a fence put up at night': ['a wall put up at night', 'a stolen field'], 'a wall put up at night': ['a stolen hill'], 'a stolen field': ['a stolen hill', 'a field and the cow in it'], 'a field and the cow in it': ['a cow with a field attached'], 'a cow with a field attached': ['a very valuable cow'], 'a stolen hill': ['most of a valley'], 'most of a valley': ['the best valley there ever was'],
  'a goat': ['two goats', 'a stolen goat'], 'a stolen goat': ['two goats', 'a prize goat'], 'two goats': ['nine goats'], 'nine goats': ['a whole herd of goats', 'nine goats and a cart'], 'nine goats and a cart': ['a cart race'], 'a cart race': ['a cart race that was not fair'], 'a prize goat': ['a goat promised at a wedding'], 'a goat promised at a wedding': ['a wedding'], 'a whole herd of goats': ['a stampede'], 'a stampede': ['a house knocked flat on purpose'],
  'a wedding': ['a wedding nobody was invited to'], 'a wedding nobody was invited to': ['a wedding, a cake and a fire'], 'a wedding, a cake and a fire': ['a house burned down at a wedding'],
  'a borrowed axe': ['an axe that came back blunt', 'an axe that never came back'], 'an axe that came back blunt': ['an axe that never came back'], 'an axe that never came back': ['three axes and a wheelbarrow', 'a magic axe'], 'three axes and a wheelbarrow': ['a whole workshop'], 'a magic axe': ['an axe that could cut stone'],
  'whose turn it was': ['whose turn it was to use the well', 'whose turn it was to speak'], 'whose turn it was to use the well': ['the well itself'], 'whose turn it was to speak': ['a speech nobody was allowed to finish'], 'the well itself': ['a poisoned well, which was only muddy'], 'a speech nobody was allowed to finish': ['who should have been mayor'],
  'a song': ['a rude song', 'a stolen song'], 'a rude song': ['a rude song with eleven verses'], 'a rude song with eleven verses': ['an insult to somebody\'s grandmother'], 'a stolen song': ['a stolen fiddle'], 'a stolen fiddle': ['a fiddle worth a house'], 'an insult to somebody\'s grandmother': ['what was said to grandmother'], 'what was said to grandmother': ['what grandmother said back'],
  'a bad haircut': ['a haircut done on purpose'], 'a haircut done on purpose': ['a stolen wig'], 'a stolen wig': ['a stolen hat'],
  'a boat': ['a borrowed boat', 'a boat with a hole in it'], 'a borrowed boat': ['a sunk boat'], 'a boat with a hole in it': ['a sunk boat'], 'a hedge': ['a hedge as tall as a house'], 'a hedge as tall as a house': ['three years without any sun'], 'three years without any sun': ['a stolen summer'], 'some cheese': ['a very large cheese'], 'a very large cheese': ['a cheese that won a prize'], 'a cheese that won a prize': ['a prize given to the wrong person'], 'a prize given to the wrong person': ['a stolen medal'], 'too much salt in some soup': ['a bowl of soup thrown across a room'], 'a bowl of soup thrown across a room': ['a poisoned dinner, which was only salty'], 'a wheelbarrow': ['a wheelbarrow and what was in it'], 'a wheelbarrow and what was in it': ['a wheelbarrow full of gold'], 'a spoon': ['a silver spoon'], 'a silver spoon': ['a chest of silver'], 'a chest of silver': ['a treasure map'], 'a sunk boat': ['three sunk boats'], 'three sunk boats': ['a sunk fleet'],
  'some beetroot': ['a cart of beetroot'], 'a cart of beetroot': ['a year\'s worth of beetroot'], 'a year\'s worth of beetroot': ['the winter everybody nearly starved'],
  'a ladder': ['a ladder taken away at the wrong moment'], 'a ladder taken away at the wrong moment': ['three days on a roof'], 'three days on a roof': ['a whole winter on a roof'],
  'a hat': ['a stolen hat'], 'a stolen hat': ['a hat that had belonged to a chief'], 'a hat that had belonged to a chief': ['who should have been chief'],
  'a hen': ['a stolen hen', 'six hens'], 'a stolen hen': ['six hens'], 'six hens': ['a hen that laid gold'], 'something said at a funeral': ['something sung at a funeral'], 'something sung at a funeral': ['somebody laughing at a funeral'], 'a dog that barked': ['a dog that bit a mayor'], 'a dog that bit a mayor': ['a wolf let in on purpose'],
  'a lost job': ['a stolen job'], 'a stolen job': ['a stolen forge'], 'a stolen forge': ['who really invented the hammer'], 'a lost election': ['a stolen election'], 'a stolen election': ['a box of votes found in a pond'], 'a box of votes found in a pond': ['a pond full of votes'], 'being thrown out of office': ['a stolen chair'], 'a stolen chair': ['a stolen throne'] };
const PLAIN = ['a ladder', 'a hat', 'a hen', 'something said at a funeral', 'a dog that barked', 'a goat', 'a fence', 'a boat', 'a hedge', 'some cheese', 'too much salt in some soup', 'a wheelbarrow', 'a spoon', 'a song', 'a borrowed axe'];
const DRIFT = ['a different goat', 'something their grandparents would not say in front of children', 'a bell rung at the wrong time', 'a matter of honour, details to follow', 'a bridge that was never built', 'half an inheritance', 'the wrong end of a cow', 'a curse, or possibly a cough'];

/* ---------- marks ---------- */
const MARK = { // what it is, what it does in words
  hoarder: ['a hoarder', 'counts the stores twice and keeps a turnip under the bed'], spender: ['a spender', 'has never owned anything for longer than a week'], peacemaker: ['a peacemaker', 'will cross the road to stop an argument'], wary: ['wary', 'sits facing the door'],
  storyteller: ['a storyteller', 'has told you this one already'], skywatcher: ['a sky watcher', 'looks up before every decision'], scrapper: ['a scrapper', 'takes most things as a challenge'], sharer: ['a sharer', 'cuts everything in half without being asked'] };
const CHILD = { // childhood event: the marks it can leave, what the generation gets called, how to say it
  hunger: [['hoarder', 'hoarder', 'sharer'], ['the Empty Bowl children', 'the Thin Soup children', 'the Turnip Winter children', 'the Bare Shelf children'], 'going hungry'],
  drought: [['hoarder', 'wary', 'sharer'], ['the Dry Years children', 'the Dusty Well children', 'the Cracked Field children', 'the No Rain children'], 'the drought'],
  sickness: [['wary', 'wary', 'sharer'], ['the Long Cough children', 'the Shut Door children', 'the Quiet Street children', 'the Nettle Tea children'], 'the sickness'],
  plenty: [['spender', 'spender', 'sharer'], ['the Full Barn children', 'the Second Helping children', 'the Fat Years children', 'the Butter children'], 'the good years'],
  fight: [['peacemaker', 'peacemaker', 'scrapper'], ['the Border Fight children', 'the Moved Fence children', 'the Bandage children'], 'the border fight'],
  split: [['wary', 'peacemaker', 'storyteller'], ['the Half Empty children', 'the Two Flags children', 'the Packed Bags children', 'the Which Side children'], 'the split'],
  festival: [['storyteller', 'spender', 'storyteller'], ['the Big Feast children', 'the Three Day Cake children', 'the Long Party children', 'the Up Past Bedtime children'], 'the festival'],
  nudge: [['skywatcher', 'skywatcher', 'storyteller'], ['the Loud Sky children', 'the Look Up children', 'the Odd Weather children', 'the Out of Nowhere children'], 'the strange thing from the sky'] };

const DID = { house: 'build the biggest house around', ocean: 'see the ocean', family: 'have a big family', town: 'start their own town', craft: 'make something that outlives them', friends: 'be liked by everyone', explore: 'find out what is out there' };
const ORDER = ['', 'the first', 'the second', 'the third', 'the fourth', 'the fifth', 'the sixth', 'the seventh', 'the eighth'];

Sim.use('families', k => {
  const { rnd, has, pick, ri, log, at, because, life, seedAt, clamp, cap, year, age, like, opin, kin, dist, cool, say, yrs, GOALS } = k;
  const F = () => k.S().families, full = p => p ? p.n + (p.sn ? ' ' + p.sn : '') : '', count = w => { const c = F().past; c[w] = (c[w] || 0) + 1; }, get = id => k.idx().get(id), okev = (...a) => a.filter(id => id && k.S().evy[id] !== undefined);
  const an = n => (/^[AEIOU]/.test(n) ? 'an ' : 'a ') + n;
  const known = id => get(id) || k.S().dead[id];

  /* ----- families ----- */
  const parity = (mo, fa) => { let h = Math.imul(mo ^ 0x5bd1, 0x9E3779B1) ^ Math.imul(fa + 77, 0x85EBCA6B); h ^= h >>> 15; return h & 1; };
  function line(id, n) { // works out which family somebody belongs to, for worlds saved before there were any
    const p = known(id); if (!p || !p.mo || n > 12) return [id, 0]; if (p.fm) return [p.fm, p.gn]; const [f, g] = line(parity(p.mo, p.fa) ? p.mo : p.fa, n + 1); return [f, g + 1];
  }
  const fam = p => { if (!p.fm) { p.fm = p.id; p.gn = 0; } return p.fm; };
  const fits = (p, o) => { const a = []; for (const [, t] of p.bio || []) a.push(t); if (p.note) a.push(p.note.replace(/^who /, '').replace(/^(one of|the first)/, 'was $1')); const m = a.length && /^died .*aged (\d+)$/.exec(a[(p.bio || []).length - 1] || ''); if (m && +m[1] >= 85) a.push('lived to ' + m[1]);
    for (const t of a) if (!/^(born|died|promised|kept a|waited|lost [A-Z])/.test(t)) for (let q = 0; q < NAMES.length; q++) if (NAMES[q][0].test(t)) { o.push({ p: p.id, pn: p.n, t, q, sc: NAMES[q][1] + (p.note ? 1 : 0) }); break; } return o; };
  const best = (o, n) => { const seen = {}; return o.sort((a, b) => b.sc - a.sc || a.p - b.p).filter(x => !seen[x.q] && (seen[x.q] = 1)).slice(0, n); };
  function earn(fm, cand, from, t) { // choose the name: the oddest story, with a push away from stories other families already use
    const N = F().names, used = {}, taken = new Set(); for (const i in N) { used[N[i].q] = (used[N[i].q] || 0) + 1; taken.add(N[i].n); }
    const L = cand.map(c => ({ ...c, sc: c.sc - (used[c.q] || 0) * .9 + rnd() * 2 })).sort((a, b) => b.sc - a.sc);
    for (const c of L) { const g = NAMES[c.q], m = g[0].exec(c.t), free = (typeof g[2] === 'function' ? g[2](m) : g[2]).filter(n => !taken.has(n)); if (!free.length) continue; const n = m && free[0] && /^(No|One|Two|Three|Four|Five|Six|Seven|Eight|Nine|Ten|\w+teen|Eleven|Twelve|Byone|Twenty)/.test(free[0]) && has(.5) ? free[0] : pick(free); N[fm] = { n, y: year(), p: c.p, pn: c.pn, why: c.t.replace(/ built a oak/, ' built an oak').replace(/^built a oak/, 'built an oak'), from: from || 0, t: t ? t.id : 0, q: c.q }; return N[fm]; }
    return null;
  }
  function surnames() {
    const S = k.S(), f = F(), Y = year(), seen = {}; for (const p of S.people) { const u = seen[fam(p)] || (seen[p.fm] = { n: 0, d: 0, top: null, L: [] }); u.n++; if (p.gn > u.d) { u.d = p.gn; u.top = p; } if (!p.sn) u.L.push(p); }
    for (const id in f.lines) if (!seen[id] || f.names[id]) delete f.lines[id];
    const ids = Object.keys(f.names); if (ids.length > 110) for (const id of ids) { if (Object.keys(f.names).length <= 110) break; if (!seen[id] && !f.grudges.some(g => g.a === +id || g.b === +id)) delete f.names[id]; }
    if (Y % 4 === 0) cousins(seen);
    for (const id in seen) { const u = seen[id]; if (f.names[id] || u.d < 3 || u.n < 3) continue; seedAt(+id, S.m, 31); if (!has(.35)) continue;
      let c = (f.lines[id] || []).slice(); for (const p of u.L) if (p.gn < u.d) fits(p, c); for (let p = u.top, n = 0; p && n < 8; n++) { const i = p.mo ? parity(p.mo, p.fa) ? p.mo : p.fa : 0; p = known(i); if (p && p.d !== undefined && p.bio) fits({ ...p, id: i }, c); }
      c = best(c, 8); const t = S.towns[u.top.town], q = earn(+id, c, 0, t); if (!q) continue; for (const p of u.L) p.sn = q.n; count('surnames'); const first = !S.first.surname; if (first) S.first.surname = Y;
      const X = q.pn; log(first ? 3 : cool('surname', 40) ? 2 : 1, 'life', first ? `There are two people called ${pick(u.L).n} in every argument now, so a family in ${t.n} has taken a second name. They are the ${q.n} family, after ${X}, who ${q.why}.` : say('surname', [
        `The family of ${X}, who ${q.why}, are all called ${q.n} now. It was not their idea.`, `People in ${t.n} have started calling a whole family ${q.n}, because ${X} once ${q.why}.`, `${u.top.n} of ${t.n} is ${an(q.n)}. So are ${k.others(u.n - 1)}. It goes back to ${X}, who ${q.why}.`, `A family in ${t.n} has earned the name ${q.n}. ${X}, who ${q.why}, is to blame.`]), at(t, { ty: 'surname', P: [...new Set([u.top.id, q.p])].filter(Boolean), w: `${u.d + 1} generations of one family` })); }
  }
  function cousins(seen) { // a name that half the world has is no use to anybody, so one town's share of a big family gets its own
    const S = k.S(), f = F(); for (const id in seen) if (f.names[id] && seen[id].n > 40 && seen[id].n > S.people.length * .1) { seedAt(+id, S.m, 46); if (!has(.6)) continue; const by = {}; for (const p of S.people) if (p.fm === +id) (by[p.town] = by[p.town] || []).push(p);
      const L = Object.keys(by).filter(i => by[i].length > 7).sort((a, b) => by[b].length - by[a].length).slice(1); if (!L.length) continue; const t = S.towns[pick(L)], g = by[t.id], c = []; for (const p of g) if (age(p) > 25 && !f.names[p.id]) fits(p, c); const b = best(c, 8), q = b.length && earn(0, b, +id, t); if (!q) continue; delete f.names[0]; f.names[q.p] = q; const old = f.names[id].n;
      for (const p of g) { p.fm = q.p; p.gn = 1; p.sn = q.n; } count('cousins'); log(1, 'life', say('cousins', [`There are ${seen[id].n} people called ${old} now, which is no help to anyone. The ones in ${t.n} go by ${q.n}, after ${q.pn}, who ${q.why}.`, `The ${old} family of ${t.n} got tired of other people's letters. They are the ${q.n} family now, after ${q.pn}, who ${q.why}.`]), at(t, { ty: 'branch', P: [q.p], w: `${seen[id].n} people with one name` })); seen[id].n -= g.length; }
  }
  function branch(p, t, e) { // somebody who leads people off to a new town may want a new name as well
    if (!p || !p.sn || !has(.4)) return; const f = F(), old = f.names[p.fm], was = p.fm, o = best(fits(p, []), 6).map(c => /^founded/.test(c.t) ? { ...c, sc: c.sc + 5 } : c), q = earn(p.id, o, was, t); if (!q) return;
    const o1 = p.sn; p.fm = p.id; p.gn = 0; p.sn = q.n; for (const i of p.kids) { const c = get(i); if (c && c.fm === was && c.town === p.town && age(c) < 16) { c.fm = p.id; c.gn = 1; c.sn = q.n; } } count('branches');
    log(1, 'life', say('branch', [`${p.n} ${o1} got to ${t.n} and stopped being ${an(o1)}. The family there are called ${q.n}.`, `There was already ${an(o1)} family back home, so ${p.n} of ${t.n} is ${an(q.n)} now.`]), at(t, { ty: 'branch', P: [p.id], by: [e], w: old ? `the ${old.n} family is ${yrs(Math.max(1, year() - old.y))} old` : '' }));
  }

  /* ----- grudges ----- */
  const side = (g, z) => { const n = F().names[g[z]]; return n ? `the ${n.n} family` : `the family of ${z === 'a' ? g.an : g.bn}`; };
  const feud = (a, b) => { if (!a || !b || a === b) return null; for (const g of F().grudges) if ((g.a === a && g.b === b) || (g.a === b && g.b === a)) return g; return null; };
  function retell(g, by, big) { // every telling improves it a little
    const S = k.S(), n = NEXT[g.cause] || DRIFT.filter(x => x !== g.cause && !g.old.includes(x)), was = g.cause; g.cause = pick(n.length ? n : PLAIN); g.old.push(was); if (g.old.length > 7) g.old.splice(1, 1); g.tellings++; g.ty = year(); g.strength = Math.min(100, g.strength + Math.max(0, 6 - g.tellings * .6)); count('tellings');
    if (big && by && (g.tellings > 1) && cool('retold' + g.id, 18)) { const t = S.towns[by.town], e = log(cool('retold', 45) ? 2 : 1, 'life', say('retold', [`${full(by)} of ${t.n} was told why they do not speak to ${g.a === by.fm ? side(g, 'b') : side(g, 'a')}. It was over ${g.cause}, apparently. It used to be ${was}.`, `The quarrel between ${side(g, 'a')} and ${side(g, 'b')} is now said to be about ${g.cause}. It began with ${g.was}, in year ${g.y}.`, `${full(by)} of ${t.n} tells it like this: it was ${g.cause}. Anyone old enough to remember ${g.was} has stopped correcting people.`]), at(t, { ty: 'retold', P: [by.id], by: okev(g.e, g.l), w: `told ${g.tellings} times in ${yrs(Math.max(1, year() - g.y))}` })); g.l = e.id; }
  }
  function hand(p, q, v, child, how) { // p's dislike of q becomes the family's
    const S = k.S(), f = F(), a = fam(p), b = fam(q); if (a === b || kin(p, q)) return; let g = feud(a, b); if (!g && !q.kids.some(i => get(i))) return; // a quarrel needs somebody on both sides to inherit it
    like(child, q, v / 2); if (child.town !== q.town) for (const i of q.kids) { const c = get(i); if (c && c.town === child.town) { like(child, c, v / 3); break; } }
    if (g) { if (year() - g.ty >= 5) retell(g, child, 1); return; }
    if (f.grudges.length >= 14) { const w = f.grudges.reduce((x, y) => y.strength < x.strength ? y : x); if (w.strength > 25) return; end(w, 'forgot'); }
    const r = f.rows.find(r => (r.a === p.id && r.b === q.id) || (r.a === q.id && r.b === p.id)), t = S.towns[p.town], c = r ? r.c : pick(PLAIN);
    g = { id: ++f.nid, a, b, an: p.n, bn: q.n, ai: p.id, bi: q.id, t: t.id, y: r ? r.y : year(), was: c, cause: c, old: [], tellings: 1, strength: Math.round(clamp(-v, 40, 90)), e: r ? r.e : 0, l: 0, ty: year() }; f.grudges.push(g); count('grudges');
    const e = log(cool('grudge', 14) ? 2 : 1, 'life', say('grudge' + how, how === 'died' ? [`${full(p)} never forgave ${full(q)} over ${c}, and has left the job to ${full(child)}.`, `${full(p)} of ${t.n} left ${full(child)} a house, a spade and a grudge against ${full(q)} over ${c}.`] : [`${full(child)} turned 16 in ${t.n} and was sat down and told about ${full(q)} and ${c}.`, `${full(child)} of ${t.n} is old enough to dislike ${full(q)} now. It is about ${c}, and it is a family thing.`]), at(t, { ty: 'grudge', P: [p.id, child.id, q.id], by: okev(g.e), w: `${p.n}'s opinion of ${q.n} was ${Math.round(v)}, on a scale from -100 to 100` })); if (!okev(g.e).length) g.e = e.id; g.l = e.id;
  }
  function end(g, how, x, y) {
    const S = k.S(), f = F(); f.grudges = f.grudges.filter(q => q !== g); count('peace_' + how); const A = side(g, 'a'), B = side(g, 'b'), n = year() - g.y, long = yrs(Math.max(1, n)), mut = g.cause !== g.was, t = x ? S.towns[x.town] : S.towns[g.t], end = t && !t.end ? t : k.S().tl[0]; if (!end) return;
    const was = mut ? ` It began in year ${g.y} over ${g.was}, and by the end it was about ${g.cause}.` : ` It was about ${g.was} the whole time.`; let s;
    if (how === 'wed') s = say('peacewed', [`${full(x)} married ${full(y)}, so ${A} and ${B} have to sit together now.`, `${A} and ${B} are at peace after ${long}, because ${full(x)} married ${full(y)} and nobody wanted two cakes.`, `${full(x)} and ${full(y)} got married without asking anyone. That is the end of the quarrel between ${A} and ${B}.`]) + was;
    else if (how === 'rescue') s = say('peaceres', [`${full(y)} pulled ${full(x)} out of the ${pick(['well', 'pond', 'river', 'mud'])} by one boot. ${A} and ${B} are speaking again after ${long}.`, `${full(x)} got stuck ${pick(['on a roof', 'down a well', 'in a snowdrift'])} and the only one with a rope was ${full(y)}. It is hard to go on hating a person after that, so ${A} and ${B} have stopped.`]) + was;
    else if (how === 'alone') s = say('peacealone', [`The quarrel between ${A} and ${B} is over. One side of it has run out of people, and the other has gone rather quiet about ${g.was}.`, `There is nobody left to carry on the quarrel between ${A} and ${B}. It was about ${g.was}, in year ${g.y}, and it was won by whoever lasted longest.`]);
    else s = say('peacegone', [`Nobody can remember why ${A} do not speak to ${B}, so they have started again. It was ${g.was}, in year ${g.y}.`, `The quarrel between ${A} and ${B} is over. It was forgotten rather than settled, after ${long}. It had been about ${g.was}.`, `${A} waved at ${B} by accident. ${B} waved back. That was that, after ${long}, and it had only ever been about ${g.was}.`]);
    s = cap(s).replace(/\. the (family|\w+ family)/g, (m, r) => '. The ' + r); const by = okev(g.e, g.l); log(how === 'forgot' || how === 'alone' ? 1 : n > 60 && cool('peace', 20) ? 2 : 1, 'life', s, at(end, { ty: 'peace', P: [x && x.id, y && y.id, known(g.ai) && g.ai, known(g.bi) && g.bi].filter(Boolean), by, w: `${long}, ${g.tellings === 1 ? 'told once' : `told ${g.tellings} times`}` }));
    if (x && y) { like(x, y, 40); like(y, x, 40); for (const p of S.people) if (p.fm === g.a || p.fm === g.b) for (let i = 0; i < p.op.length; i += 2) if (p.op[i + 1] < 0) { const q = get(p.op[i]); if (q && q.fm !== p.fm && (q.fm === g.a || q.fm === g.b)) p.op[i + 1] = Math.round(p.op[i + 1] * .3); } }
  }
  function wed(a, b) { a.sp = b.id; b.sp = a.id; k.hook('married', a, b); k.emit('wedding', { a: a.id, b: b.id }); like(a, b, 50); like(b, a, 50); life(a, `married ${b.n}`); life(b, `married ${a.n}`); }
  function feuds() {
    const S = k.S(), f = F(), Y = year(); f.rows = f.rows.filter(r => Y - r.y < 45);
    seedAt(72, S.m, 45); if (S.people.length > 40 && has(.3)) { // most quarrels start small, in a town, between people with children to tell
      const p = pick(S.people), t = S.towns[p.town]; let q = null, w = 25; if (age(p) > 26 && age(p) < 66 && p.kids.length) for (let i = 0; i < p.op.length; i += 2) { const o = get(p.op[i]); if (o && p.op[i + 1] < w && o.town === p.town && o.fm !== p.fm && o.sp !== p.id && age(o) > 22 && !kin(p, o)) { q = o; w = p.op[i + 1]; } }
      if (q) { const c = pick(PLAIN); like(p, q, -75 - w); like(q, p, -65); log(1, 'life', say('row', [`${full(p)} and ${full(q)} of ${t.n} have stopped speaking over ${c}.`, `${full(p)} and ${full(q)} had words in the middle of ${t.n} over ${c}. Several of the words were new.`, `${full(q)} said something to ${full(p)} in ${t.n} over ${c}, and it cannot be unsaid.`]), at(t, { ty: 'quarrel', P: [p.id, q.id], w: w < 0 ? `an opinion of ${Math.round(w)} to start with, on a scale from -100 to 100` : 'nothing much, until then' })); } }
    for (const p of S.people) { const a = Math.floor(age(p)); if (a !== 16) continue; for (const i of [p.mo, p.fa]) { const m = get(i); if (!m || m.fm !== p.fm) continue; for (let j = 0; j < m.op.length; j += 2) if (m.op[j + 1] <= -55) { const q = get(m.op[j]); if (q && q.id !== p.id && q.id !== m.sp) { seedAt(p.u, S.m, 32); hand(m, q, m.op[j + 1], p, 'grown'); break; } } }
      for (const g of f.grudges) if ((g.a === p.fm || g.b === p.fm) && Y - g.ty >= 6) { seedAt(p.u, S.m, 33); if (has(.7)) { const o = S.people.find(q => q.town === p.town && q.fm === (g.a === p.fm ? g.b : g.a) && age(q) > 12); if (o) like(p, o, -g.strength / 2); retell(g, p, 1); } } }
    for (const g of f.grudges.slice()) {
      seedAt(g.id * 7919, S.m, 34); const A = [], B = []; for (const p of S.people) if (p.fm === g.a) A.push(p); else if (p.fm === g.b) B.push(p); const near = A.length && B.length && A.some(a => B.some(b => a.town === b.town)); g.strength = Math.round((g.strength - (near ? 1.3 : 2.6)) * 10) / 10;
      if (!A.length || !B.length || g.strength < 6) { end(g, g.strength < 6 ? 'forgot' : 'alone'); continue; } if (!near || Y - g.y < 12) continue;
      if (has(.03)) { const x = A.concat(B).filter(p => age(p) > 4 && age(p) < 60), v = x.length ? pick(x) : null, y = v && (v.fm === g.a ? B : A).filter(p => p.town === v.town && age(p) > 14 && age(p) < 65); if (y && y.length) { const h = pick(y); life(h, `fished ${v.n} out of trouble and ended the quarrel`); life(v, `was rescued by ${h.n}, of all people`); end(g, 'rescue', v, h); continue; } }
      if (has(.15)) { const one = A.filter(p => !p.sp && age(p) >= 18 && age(p) < 40 && !(p.wait > S.m)); let done = 0; for (const a of one) { if (done) break; const b = B.find(b => b.town === a.town && b.s !== a.s && !b.sp && age(b) >= 18 && age(b) < 40 && Math.abs(age(a) - age(b)) < 12 && !(b.wait > S.m) && !kin(a, b)); if (b) { done = 1; wed(a, b); } } }
    }
  }

  /* ----- marks and generations ----- */
  function childhood(c, T, eid) {
    const S = k.S(), f = F(), Y = year(), by = {}, D = CHILD[c]; let n = 0; const got = []; for (const p of S.people) { if (p.mark || !T.includes(p.town)) continue; const a = age(p); if (a < 5 || a >= 16) continue; seedAt(p.u, S.m, 35); if (!has(.85)) continue; let m = pick(D[0]); if (c === 'sickness' && p.tr.kind > .75) m = 'sharer'; p.mark = { k: m, c, e: eid, y: Y, g: 0 }; by[p.town] = (by[p.town] || 0) + 1; got.push(p); n++;
      if (m === 'scrapper') p.tr.bold = Math.min(1, p.tr.bold + .1); if (m === 'peacemaker') p.tr.kind = Math.min(1, p.tr.kind + .08); if (m === 'skywatcher') p.tr.devout = Math.min(1, p.tr.devout + .1); life(p, c === 'hunger' ? 'grew up hungry' : `grew up during ${D[2]}`); }
    if (!n) return; f.past.marked = (f.past.marked || 0) + n; const t = S.towns[Object.keys(by).sort((a, b) => by[b] - by[a])[0]]; seedAt(t.u, S.m, 36);
    if (n < 9 || (f.gens.some(g => Y - g.y < 9 && g.t === t.id))) return; let free = D[1].filter(x => !f.gens.some(g => g.n === x)); const nm = free.length ? pick(free) : `${pick(D[1])} of ${t.n}`; if (f.gens.some(g => g.n === nm)) return;
    const g = { id: ++f.gid, n: nm, c, k: 0, y: Y, t: t.id, e: eid, num: n, run: [] }, m = {}; for (const p of got) { p.mark.g = g.id; m[p.mark.k] = (m[p.mark.k] || 0) + 1; } g.k = Object.keys(m).sort((a, b) => m[b] - m[a])[0]; f.gens.push(g); if (f.gens.length > 26) { const live = new Set(S.people.map(p => p.mark && p.mark.g)), i = f.gens.findIndex(q => !live.has(q.id)); f.gens.splice(i < 0 ? 0 : i, 1); } count('generations');
    const e = log(cool('gens', 25) ? 2 : 1, 'life', say('gens', [`${n} children in and around ${t.n} will remember ${D[2]}. People call them ${nm}.`, `The young ones of ${t.n} are ${nm} now, and always will be. ${{ hoarder: 'They hide bread.', spender: 'They have never seen an empty shelf.', wary: 'They knock before opening their own doors.', peacemaker: 'They do not like shouting.', storyteller: 'They already tell it better than it happened.', skywatcher: 'They walk about looking up.', scrapper: 'They have started a club, with sticks.', sharer: 'They cut everything in half.' }[g.k]}`]), at(t, { ty: 'generation', T, P: got.slice(0, 6).map(p => p.id), by: [eid], w: `${n} children between 5 and 15` })); g.l = e.id;
  }
  function marks() {
    const S = k.S(), f = F(), Y = year(), c = {}; for (const p of S.people) { if (age(p) < 16) continue; const m = c[p.town] || (c[p.town] = { n: 0 }); m.n++; if (p.mark) { m[p.mark.k] = (m[p.mark.k] || 0) + 1; if (p.mark.k === 'hoarder') p.w = (p.w || 0) + .12; else if (p.mark.k === 'spender') p.w = (p.w || 0) * .985; } }
    for (const t of S.tl) { const m = c[t.id] || { n: 1 }, o = {}; for (const i in m) if (i !== 'n') o[i] = Math.round(m[i] / m.n * 100) / 100; t.mk = o;
      t.fat = t.pop > 9 && t.food > t.pop * 1.5 && !t.hungry ? (t.fat || 0) + 1 : Math.min(0, t.fat || 0); if (t.fat > 7 && cool('plenty', 18)) { t.fat = -60; seedAt(t.u, S.m, 37); const e = log(1, 'town', say('plenty', [`${t.n} has had one good year after another. The children think this is normal.`, `The barns in ${t.n} have not been empty for years. Somebody has started feeding the ducks cake.`]), at(t, { ty: 'plenty', w: `${Math.round(t.food / t.pop * 10) / 10} years of food in store` })); f.q.push({ c: 'plenty', T: [t.id], e: e.id }); }
      const l = get(t.ld); if (!l || !l.mark || !l.mark.g) continue; const g = f.gens.find(q => q.id === l.mark.g); if (!g || g.run.includes(t.id)) continue; g.run.push(t.id); if (g.run.length > 8) g.run.shift(); const first = g.run.length === 1; count('markedleaders'); if (!first && !cool('markl', 12)) continue; seedAt(t.u, S.m, 38);
      const does = { hoarder: ['The stores are being counted twice.', 'There is a lock on the barn, and a lock on the lock.'], spender: ['There will be a party. There may not be a roof.', 'The barn doors are open.'], wary: ['The gate shuts at sunset now.', 'Visitors are asked to stand where they can be seen.'], peacemaker: ['The first order was for everybody to sit down.', 'Shouting is now done by appointment.'], storyteller: ['Meetings are longer, and have a beginning, a middle and an end.', 'Nobody has had to vote, but everybody has had to listen.'], skywatcher: ['Meetings are held outside, in case.', 'Nothing is decided on a cloudy day.'], scrapper: ['The fence has been moved a little, to see what happens.', 'There have been several races.'], sharer: ['Dinner is now everyone\'s dinner.', 'The biggest house has guests in it.'] }[l.mark.k], gn = g.n.replace(/ children/, ' child').replace(/^the/, 'a').replace(/^a ([AEIOU])/, 'an $1');
      log(first && cool('marklead', 12) ? 2 : 1, 'gov', first ? `${full(l)} runs ${t.n} now, the first of ${g.n} to be in charge of anything. ${pick(does)}` : `${t.n} is run by ${gn}, ${full(l)}. ${pick(does)}`, at(t, { ty: 'marked', P: [l.id], by: okev(g.l, g.e), w: `${l.n} was ${Math.max(5, Math.floor(age(l) - (Y - l.mark.y)))} at the time` })); }
  }

  /* ----- presumed lost ----- */
  function vanish(p) { // out of the world, but not dead: the same tidying that a death does
    const S = k.S(), f = F(), t = S.towns[p.town], sp = get(p.sp), a = Math.floor(age(p)), kids = p.kids.map(get).filter(Boolean), keep = [];
    for (const i of S.items) if (i.h === p.id) { const to = kids[0] || sp; keep.push(i.id); if (to) { i.h = to.id; i.n2++; i.l.push([year(), to.n]); if (i.l.length > 14) i.l.splice(1, 1); } else { i.h = 0; i.at = t.id; i.l.push([year(), 'lost']); } }
    if (t.ld === p.id) { t.ld = 0; t.lastld = p.id; } if (p.j) { p.lj = p.j; p.j = ''; } if (sp) { sp.sp = 0; sp.wait = S.m + 60; life(sp, `waited for ${p.n}`); }
    const spid = p.sp; p.sp = 0; p.h = -1; p.away = [year(), 0]; life(p, `left ${t.n} for a short walk`); S.people = S.people.filter(q => q !== p); k.idx().delete(p.id); p.gone = 1; S.nd++;
    S.dead[p.id] = { n: p.n, b: p.b, d: S.m, mo: p.mo, fa: p.fa, c: p.clan, s: p.s, bio: p.bio, ...(p.note ? { note: p.note } : {}), away: 1, ...(p.sn ? { sn: p.sn } : {}) }; k.emit('away', { p }); count('vanished');
    const e = log(cool('vanish', 40) ? 2 : 1, 'wild', say('vanish', [`${full(p)} of ${t.n} went out to see what was behind the hill, and has not come back.`, `${full(p)} left ${t.n} with a loaf and a stick, saying something about being home for supper. That was a while ago.`, `Nobody in ${t.n} has seen ${full(p)} since the spring. The boots are gone too, which is thought to be a good sign.`, `${full(p)}, aged ${a}, followed a noise out of ${t.n}. The noise has since come back.`, `${full(p)} of ${t.n} borrowed a bucket and walked off whistling. Neither the bucket nor the whistling has been heard of since.`, `${full(p)}, aged ${a}, told everyone in ${t.n} there was something over the next hill. There must have been.`]) + (sp ? ` ${sp.n} still lays the table for two.` : ''), at(t, { ty: 'vanished', P: [p.id, sp && sp.id].filter(Boolean), w: p.tr.bold > p.tr.curious ? 'bolder than most' : 'more curious than most' }));
    const gone = 48 + ri(193), back = has(.55) && a + gone / 12 < 76 ? S.m + gone : 0; f.away.push({ p, y: year(), m: S.m, t: t.id, sp: spid, e: e.id, back, items: keep });
  }
  function comeback(w) {
    const S = k.S(), f = F(), p = w.p, Y = year(), n = Y - w.y; let sp = get(w.sp), t = S.towns[w.t]; if (sp && !sp.sp && sp.town !== undefined) t = S.towns[sp.town]; if (!t || t.end) t = S.tl.slice().sort((a, b) => dist(a, t || a) - dist(b, t || b))[0]; if (!t) return false; const home = t.id === w.t;
    delete p.gone; p.town = t.id; p.clan = t.clan; p.h = -1; p.sp = 0; p.j = ''; p.away = [w.y, Y]; if (p.wait) delete p.wait; if (p.f && S.faiths[p.f] && has(.3)) p.f = 0; S.people.push(p); k.idx().set(p.id, p); S.nd--; delete S.dead[p.id]; t.pop++;
    life(p, `walked back in after ${yrs(n)}, presumed lost`); p.note = p.note || 'who came back'; const P = [p.id], bits = [], first = say('back', [`${full(p)} walked back into ${t.n} after ${yrs(n)} and asked what was for supper.`, `${full(p)}, missing for ${yrs(n)}, turned up in ${t.n} with a beard and an opinion about soup.`.replace('a beard', p.s ? 'a beard' : 'a new coat'), `${full(p)} came home to ${t.n} after ${yrs(n)}. There was a small stone with their name on it, which they have kept.`, `${full(p)} came back to ${t.n} ${yrs(n)} after everyone had said such nice things about them.`]);
    if (!home) bits.push(`Home is not where it was, so this will have to do.`);
    if (sp && !sp.sp) { sp.sp = p.id; p.sp = sp.id; delete sp.wait; P.push(sp.id); if (sp.h >= 0) p.h = sp.h; like(sp, p, -15); life(sp, `got ${p.n} back`); bits.push(say('backsp', [`${sp.n} had waited, and has a list.`, `${sp.n} had kept the chair, and has some questions.`])); }
    else if (sp) { const o = get(sp.sp); P.push(sp.id); like(sp, p, -25); like(p, sp, -30); if (o) { P.push(o.id); like(p, o, -45); like(o, p, -35); } life(p, `found ${sp.n} married to somebody else`); bits.push(say('backwed', [`${sp.n} is married to ${o ? o.n : 'somebody else'} now. Dinner was quiet.`, `${sp.n} had married ${o ? o.n : 'again'} in the meantime, and somebody has had to find another chair.`])); }
    let top = 0; for (const u of S.tl) top = Math.max(top, u.tool); if (p.k < Math.min(top, t.tool + 1) && has(.6)) { p.k++; bits.push(say('backk', [`They have learned how ${k.TOOLS[p.k]} tools are made, and will show anyone who asks.`, `They know how to make ${k.TOOLS[p.k]} tools now. They will not say who taught them.`, `They came back knowing about ${k.TOOLS[p.k]} tools, and several things about ducks.`])); }
    else if (has(.7)) { const it = k.heirloom(p, 0), th = pick(['shell', 'compass', 'blue bottle', 'stone egg', 'whistle', 'brass key', 'very small chair', 'jar of sand', 'left boot']); if (p.g === 'craft') p.gd = w.gd || 0; it.name = it.name.replace(/, the .*/, `, the ${th}`); it.by = 'Someone far away'; p.bio[p.bio.length - 1][1] = `brought home ${it.name}`; bits.push(`They brought back a ${th} and will not say what it is for.`); }
    else bits.push(say('backst', ['They say there is a town out there where the goats vote.', 'They say the sea has another side, and that it is much the same.', 'They say they were only gone a week.', 'They say it was mostly hills.', 'The story takes four hours, and there is a song in it.']));
    if (p.g === 'explore') p.gd = 1; for (const i of p.kids) { const c = get(i); if (c && age(c) < n + 4) like(c, p, -12); } count('returned'); k.emit('return', { p });
    log(n > 11 || cool('back', 40) ? 2 : 1, 'wild', [first, ...bits.slice(0, 3)].join(' '), at(t, { ty: 'returned', P, by: okev(w.e), w: `gone ${yrs(n)}` })); return true;
  }
  function lost() {
    const S = k.S(), f = F(), Y = year(); seedAt(71, S.m, 39);
    if (S.people.length > 45 && f.away.length < 5 && Y - (f.lv || -99) > 9 && has(.034)) { const L = S.people.filter(p => { const a = age(p); return a >= 19 && a < 52 && p.id > 2 && (p.tr.bold > .68 || p.tr.curious > .68) && !p.kids.some(i => { const c = get(i); return c && age(c) < 4; }) && S.towns[p.town].pop > 8; }); if (L.length) { f.lv = Y; vanish(pick(L)); } }
    for (const w of f.away.slice()) {
      if (Y - w.y > 20 && !w.back) { f.away = f.away.filter(q => q !== w); const d = S.dead[w.p.id], t = S.towns[w.t]; if (d) { delete d.away; d.lost = 1; } count('givenup'); if (t && !t.end) { seedAt(w.p.u, S.m, 41); log(1, 'life', say('givenup', [`${t.n} has stopped leaving a light on for ${full(w.p)}, who went for a walk in year ${w.y}.`, `It is twenty years since ${full(w.p)} left ${t.n}. Their name has gone up on the wall, spelled wrong.`]), at(t, { ty: 'givenup', P: d ? [w.p.id] : [], by: okev(w.e), w: 'gone more than 20 years' })); } } }
  }

  /* ----- unfinished business ----- */
  function promise(p, t) {
    if (p.gd || age(p) <= 50) return; const n = p.pr && !p.pr.ok ? p.pr.n : 0; count('unmet'); const L = p.kids.map(get).filter(c => c && !c.gone && age(c) >= 6 && !(c.pr && !c.pr.ok)); if (!L.length || !has(.4 + n * .13)) { if (n) count('dropped'); return; }
    const c = L.find(q => !q.gd && q.fm === p.fm) || L.find(q => !q.gd) || L[0], old = n ? p.pr : null; c.g = p.g; c.gd = 0; c.pr = { g: p.g, n: n + 1, f: old ? old.f : p.id, fn: old ? old.fn : p.n, by: p.id, y: old ? old.y : year(), e: old ? old.e : 0, l: old ? old.l : 0 }; count('promises'); if (n) count('promise_again'); life(c, `promised ${p.n} they would ${DID[p.g]}`);
    if (old ? n >= 2 || !okev(old.e).length : cool('vow' + t.id, 16)) { const first = c.pr.fn, e = log(n >= 2 && cool('promise', 30) ? 2 : 1, 'life', old ? say('promise2', [`${full(p)} of ${t.n} never managed to ${DID[p.g]} either. Now it is up to ${full(c)}. ${first} started this in year ${c.pr.y}.`, `${full(c)} has inherited the job of trying to ${DID[p.g]}. ${cap(ORDER[n + 1] || 'yet another')} in the family to try.`]) : say('promise', [`${full(p)} never got to ${DID[p.g]}, and made ${full(c)} promise to do it.`, `${full(c)} of ${t.n} promised ${full(p)} they would ${DID[p.g]}. It was said quite quickly.`, `${full(p)} of ${t.n} always meant to ${DID[p.g]}. ${full(c)} has been left the list.`]), at(t, { ty: 'promise', P: [p.id, c.id], by: old ? okev(old.e, old.l) : [], w: n ? `${n + 1} generations of trying` : `${Math.floor(age(p))} years was not quite enough` })); c.pr.l = e.id; if (!old || !okev(c.pr.e).length) c.pr.e = e.id; }
  }
  function kept() {
    const S = k.S(), Y = year(); for (const p of S.people) { const q = p.pr; if (!q || q.ok) continue; const t = S.towns[p.town]; let how = '';
      if (!p.gd && age(p) > 21 && age(p) < 80) { seedAt(p.u, S.m, 42); if (has(.012 + q.n * .014)) { const g = q.g; // a push from everybody watching
        if (g === 'ocean') { p.gd = 1; how = pick(['Said it was wet.', 'Stood in it up to the knees, on behalf of the family.']); } else if (g === 'craft') { k.heirloom(p, p.k); p.gd = 1; how = `It is ${S.items[S.items.length - 1].name}, and nobody is allowed to touch it.`; } else if (g === 'explore') { p.gd = 1; how = pick(['It turns out to be mostly hills.', 'What is out there is a very surprised goat.']); }
        else if (g === 'friends') { if (p.op.filter((x, i) => i % 2 && x > 35).length > 2) { p.gd = 1; how = 'There was a show of hands.'; } } else if (g === 'family') { if (p.kids.length > 2) { p.gd = 1; how = `${p.kids.length} children were counted. It was agreed that this was plenty.`; } } else if (g === 'house') { const b = S.bl[p.h]; if (b && b.k === 'house' && !b.ruin) { b.z = 4; S.v++; p.gd = 1; how = 'It has a room for the stairs.'; } }
        else if (g === 'town' && q.n > 1) { p.gd = 1; how = `It is one shed and a sign, just outside ${t.n}, but the sign is very clear.`; } if (p.gd) life(p, `kept a promise made to ${q.fn}`); } }
      if (!p.gd) continue; q.ok = Y; seedAt(p.u, S.m, 43); count('kept'); f_n(q.n); if (!okev(q.e, q.l).length && q.n < 2) { life(p, `kept a promise made to ${q.fn}`); continue; } const d = { house: 'built the biggest house around', ocean: 'saw the ocean', family: 'has a big family', town: 'started a town', craft: 'made something that will outlive them', friends: 'is liked by everyone', explore: 'found out what is out there' }[q.g], n = q.n, long = yrs(Math.max(1, Y - q.y));
      log(n > 3 && cool('kept4', 60) ? 3 : n > 1 && cool('kept', 14) ? 2 : 1, 'life', (n === 1 ? say('kept1', [`${full(p)} of ${t.n} ${d}, as promised to ${q.fn} in year ${q.y}.`, `${q.fn} wanted to ${DID[q.g]} and ran out of time. ${full(p)} ${d}.`]) : say('kept2', [`${full(p)} of ${t.n} ${d}. ${q.fn} first wanted that in year ${q.y}, and it has taken the family ${n + 1} generations.`, `It took ${long}, but the family of ${q.fn} can stop now. ${full(p)} of ${t.n} ${d}.`])) + (how ? ' ' + how : ''), at(t, { ty: 'promisekept', P: [p.id, known(q.f) && q.f].filter(Boolean), by: okev(q.e, q.l), w: `${n === 1 ? 'one promise' : n + ' promises'} over ${long}` })); }
  }
  const f_n = n => { const c = F().past; c.longest = Math.max(c.longest || 0, n); };

  /* ----- what happened this month ----- */
  function queue(e) {
    const S = k.S(), f = F(), q = f.q, own = e.ty; if (q.length > 30) return; const T = e.T; let c = '';
    if (own === 'hungry') c = 'hunger'; else if (own === 'drought') c = 'drought'; else if (own === 'plague') c = 'sickness'; else if (own === 'fight') c = 'fight'; else if (own === 'split' || own === 'secede') c = 'split'; else if (own === 'nudge' || e.k === 'god' || own === 'star') c = 'nudge'; else if (/held a (feast|fair)|a festival/.test(e.t)) c = 'festival';
    if (c && T.length) q.push({ c, T: own === 'fight' ? T.slice() : own === 'split' ? T.slice(0, 2) : T.slice(), e: e.id });
    if (own === 'found' || own === 'split') q.push({ c: 'founder', p: e.P[0], e: e.id, T });
    if (own === 'quarrel' && e.P.length > 1) { const m = / over ([^.,]+)/.exec(e.t); q.push({ c: 'row', p: e.P[0], o: e.P[1], w: m ? m[1] : 'a hat', e: e.id, T, d: 26 }); }
    else if (own === 'sacked' && e.P.length > 1) q.push({ c: 'row', p: e.P[0], o: e.P[1], w: 'a lost job', e: e.id, T, d: 30 });
    else if (own === 'leader' && e.P.length > 1) q.push({ c: 'row', p: e.P[1], o: e.P[0], w: 'a lost election', e: e.id, T, d: 12 });
    else if (own === 'ousted' && e.P.length) q.push({ c: 'ousted', p: e.P[0], e: e.id, T });
    if (!e.P.length && T.length) for (const [r, t] of DEEDS) { const m = r.exec(e.t); if (m) { q.push({ c: 'deed', n: m[1], w: t, e: e.id, T }); break; } }
  }
  function deal(x) {
    const S = k.S(), f = F(); if (CHILD[x.c]) return childhood(x.c, x.T, x.e); const p = get(x.p), t = S.towns[x.T[0]]; if (!t) return; seedAt(t.u, S.m, 44);
    if (x.c === 'founder') return branch(p, t, x.e); if (x.c === 'deed') { const q = S.people.find(q => q.town === t.id && q.n === x.n && age(q) > 14); if (q) life(q, x.w); return; }
    if (x.c === 'wed') { const a = p, b = get(x.o), g = a && b && feud(a.fm, b.fm); if (g) { life(a, `ended the quarrel over ${g.cause} by getting married`); end(g, 'wed', a, b); } return; }
    const row = (a, b, w, d) => { if (!a || !b || a === b) return; like(a, b, -d); if (d > 20) like(b, a, -d); f.rows = f.rows.filter(r => !(r.a === a.id && r.b === b.id)); f.rows.push({ a: a.id, b: b.id, c: w, e: x.e, y: year() }); if (f.rows.length > 60) f.rows.shift(); };
    if (x.c === 'row') { const o = get(x.o); if (p && o && x.d > 20) life(p, `fell out with ${o.n} over ${x.w}`); row(p, o, x.w, x.d); }
    if (x.c === 'ousted' && p) { const l = get(t.ld); if (l) row(p, l, 'being thrown out of office', 60); }
  }

  const has_ = (p, m) => p && p.mark && p.mark.k === m ? 1 : 0;
  const mod = {
    full, side, family: id => F().names[id] || null, grudgeOf: p => F().grudges.filter(g => g.a === p.fm || g.b === p.fm), NAMES, NEXT, DRIFT, PLAIN,
    load() { const S = k.S(); if (S.families) return; S.families = { names: {}, lines: {}, grudges: [], gens: [], away: [], rows: [], q: [], past: {}, nid: 0, gid: 0, lv: 0 }; for (const p of S.people.slice().sort((a, b) => a.id - b.id)) if (!p.fm) { const [a, g] = line(p.id, 0); p.fm = a; p.gn = g; } },
    born(b, m, fa) { const o = parity(b.mo, b.fa) ? m : fa; b.fm = fam(o); b.gn = o.gn + 1; if (o.sn) b.sn = o.sn; },
    married(a, b) { if (feud(fam(a), fam(b))) F().q.push({ c: 'wed', p: a.id, o: b.id, T: [a.town] }); if (a.wait) delete a.wait; if (b.wait) delete b.wait; },
    died(p, t) { const S = k.S(), f = F(); fam(p); const d = S.dead[p.id]; if (d && (d.bio || d.note)) { if (p.sn) d.sn = p.sn; if (p.mark) d.mark = p.mark; }
      if (!f.names[p.fm] && p.kids.length) f.lines[p.fm] = best(fits(p, f.lines[p.fm] || []), 4);
      promise(p, t); if (age(p) > 20) for (let i = 0; i < p.op.length; i += 2) if (p.op[i + 1] <= -55) { const q = get(p.op[i]), c = q && p.kids.map(get).find(c => c && !c.gone && c.id !== q.id && age(c) > 4); if (c) { hand(p, q, p.op[i + 1], c, 'died'); break; } } },
    event(e) { if (F()) queue(e); },
    month() { const S = k.S(), f = F(); for (const p of S.people) if (!p.fm) fam(p); while (f.q.length) deal(f.q.shift()); if (f.away.length) for (const w of f.away.slice()) if (w.back && S.m >= w.back) { seedAt(w.p.u, S.m, 40); if (comeback(w)) f.away = f.away.filter(q => q !== w); } },
    year() { marks(); feuds(); surnames(); lost(); kept(); while (F().q.length) deal(F().q.shift()); },
    f: {
      death: (v, { p, a }) => a > 14 && has_(p, 'wary') ? v * .94 : v,
      opinion: (v, { p, o }) => { const g = F().grudges.length && feud(p.fm, o.fm); return v + (has_(p, 'peacemaker') ? 1.2 : has_(p, 'sharer') ? .8 : has_(p, 'wary') ? -.7 : has_(p, 'scrapper') ? -.8 : 0) + (g ? -1.5 - g.strength / 16 : 0); },
      marry: (v, { p, c }) => { const m = k.S().m; return v && !(p.wait > m) && !(c.wait > m); },
      crop: (v, { t }) => { const m = t.mk; return m ? v * (1 + (m.hoarder || 0) * .05 + (m.wary || 0) * .01 - (m.spender || 0) * .04) : v; },
      vote: (v, { p, c, t }) => { const a = p.mark, b = c.mark, g = feud(p.fm, c.fm); return v + (a && b ? (a.g && a.g === b.g ? 11 : a.k === b.k ? 6 : 0) : 0) + (a && a.k === 'peacemaker' ? -c.tr.bold * 7 : a && a.k === 'hoarder' && b && b.k === 'spender' ? -9 : 0) + (b && b.k === 'storyteller' ? 4 : 0) + (g ? -g.strength / 4 : 0); },
      approval: (v, { t, l }) => { const m = t.mk || {}, b = l.mark; if (!b) return v; const lean = t.pop ? t.food / t.pop : 0; return v + (m[b.k] || 0) * 3 + (b.k === 'hoarder' ? (t.hungry ? 2 : lean > 1.4 ? -.7 : .2) : b.k === 'spender' ? (lean > 1 ? .8 : -1.4) : b.k === 'peacemaker' || b.k === 'sharer' ? .5 : b.k === 'scrapper' ? -.5 : 0); },
      hire: (v, { p, l }) => { const g = l && feud(p.fm, l.fm); return g ? v - .3 : v; },
      relation: (v, { A, B }) => { let s = 0; for (const c of [A, B]) { const t = k.S().towns[c.seat], m = t && t.mk, l = t && get(t.ld); if (m) s += (m.peacemaker || 0) * .8 + (m.sharer || 0) * .3 - (m.wary || 0) * .25 - (m.scrapper || 0) * .6; if (l && l.mark) s += has_(l, 'peacemaker') * .4 - has_(l, 'scrapper') * .4; } return v + s; },
      loyalty: (why, { t, s }) => { const a = get(t.ld), b = get(s.ld), g = a && b && feud(a.fm, b.fm); if (g) why['an old family quarrel'] = -1.2 - g.strength / 60; const m = t.mk; if (m && m.peacemaker) why['people who dislike arguments'] = m.peacemaker * 1.2; return why; } } };

  /* ----- for the screens ----- */
  const quarrel = (g, z) => `${cap(side(g, z))} says it is over ${g.cause}.${g.cause === g.was ? '' : ` It was really over ${g.was}, in year ${g.y}.`}`;
  mod.info = {
    person(p) { const f = F(), o = []; if (!f) return o; const n = f.names[p.fm]; if (p.sn && n) o.push(['Family name', `${n.n}, after {p:${n.p}}, who ${n.why}`]); if (n && n.from && f.names[n.from]) o.push(['Branch of', `the ${f.names[n.from].n} family`]);
      if (p.mark) { const g = f.gens.find(g => g.id === p.mark.g); o.push(['Marked by', `${CHILD[p.mark.c][2]} in year ${p.mark.y}, as a child${g ? `, one of ${g.n}` : ''}`], ['It made them', `${MARK[p.mark.k][0]}: ${MARK[p.mark.k][1]}`]); }
      if (p.pr) o.push([p.pr.ok ? 'Promise kept' : 'Unfinished business', `${p.pr.ok ? 'did' : 'promised to'} ${DID[p.pr.g]}${p.pr.ok ? ` in year ${p.pr.ok}` : ''}, for {p:${p.pr.f}}, who wanted it in year ${p.pr.y}${p.pr.n > 1 ? `. ${p.pr.n + 1} generations so far` : ''}`.replace(/^did (\w+)/, (m, v) => 'managed to ' + v)]);
      for (const g of f.grudges.filter(g => g.a === p.fm || g.b === p.fm).slice(0, 2)) { const z = g.a === p.fm ? 'b' : 'a'; o.push(['Old quarrel', `with ${side(g, z)}, over ${g.cause}${g.cause === g.was ? '' : `. It began in year ${g.y} over ${g.was}`}`]); }
      if (p.away) o.push(['Was away', p.away[1] ? `from year ${p.away[0]} to year ${p.away[1]}` : `since year ${p.away[0]}`]); if (p.wait > k.S().m) o.push(['Waiting', 'their partner went for a walk and is late']); return o; },
    town(t) { const f = F(), S = k.S(), o = [], c = {}, m = {}; if (!f) return o; for (const p of S.people) if (p.town === t.id) { if (p.sn) c[p.sn] = (c[p.sn] || 0) + 1; if (p.mark && p.mark.g) m[p.mark.g] = (m[p.mark.g] || 0) + 1; } const L = Object.keys(c).sort((a, b) => c[b] - c[a]).slice(0, 4); if (L.length) o.push(['Main families', L.map(n => `${n} (${c[n]})`).join(', ')]);
      const g = f.gens.filter(g => m[g.id]).sort((a, b) => m[b.id] - m[a.id])[0]; if (g) o.push(['Its generation', `${g.n}, ${m[g.id]} still here`]); for (const q of f.grudges.filter(q => q.t === t.id).slice(0, 2)) o.push(['Old quarrel', `${side(q, 'a')} and ${side(q, 'b')}, over ${q.cause}`]); const w = f.away.filter(w => w.t === t.id); if (w.length) o.push(['Missing', w.map(w => `{p:${w.p.id}} since year ${w.y}`).join(', ')]); return o; },
    clan(c) { const S = k.S(), n = {}, o = []; for (const p of S.people) if (p.clan === c.id && p.sn) n[p.sn] = (n[p.sn] || 0) + 1; const b = Object.keys(n).sort((a, b) => n[b] - n[a])[0]; if (b) o.push(['Biggest family', `${b}, ${n[b]} people`]); return o; },
    world() { const f = F(), o = []; if (!f) return o; const n = Object.keys(f.names).length; if (n) o.push(['Family names', '' + n]); for (const g of f.grudges.slice().sort((a, b) => b.strength - a.strength).slice(0, 4)) o.push(['Quarrel', `${cap(side(g, 'a'))} and ${side(g, 'b')}. Now: ${g.cause}. Then: ${g.was}, year ${g.y}`]); for (const g of f.gens.slice(-3)) o.push(['Generation', `${cap(g.n)}, year ${g.y}, ${g.num} of them${g.run.length ? `, have run ${g.run.length} ${g.run.length === 1 ? 'town' : 'towns'}` : ''}`]); if (f.away.length) o.push(['Presumed lost', f.away.map(w => `{p:${w.p.id}}`).join(', ')]); return o; } };
  mod.quarrel = quarrel; return mod;
});
if (typeof module !== 'undefined') module.exports = Sim; }

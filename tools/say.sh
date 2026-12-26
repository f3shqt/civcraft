#!/bin/bash
# say.sh FROM TO "message"  : post to the shared board. TO is an agent name or ALL.
flock /tmp/board.lock bash -c 'printf "%s | %s -> %s | %s\n" "$(date +%H:%M)" "$0" "$1" "$2" >> /home/claude/swarm/BOARD.md' "$1" "$2" "$3"

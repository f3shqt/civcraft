#!/bin/bash
# heavy.sh cmd... : anything over ~5 seconds of CPU or any browser goes through here. Two CPU cores are shared by everyone, so it queues.
for i in $(seq 1 600); do for n in 1 2; do exec 9>/tmp/heavy$n.lock; if flock -n 9; then timeout 300 "$@"; exit $?; fi; done; sleep 1; done

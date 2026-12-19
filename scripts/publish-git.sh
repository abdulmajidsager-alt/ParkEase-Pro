#!/usr/bin/env sh
# Usage: ./scripts/publish-git.sh https://github.com/USERNAME/REPOSITORY.git
set -eu
REMOTE_URL="${1:-}"
if [ -z "$REMOTE_URL" ]; then echo "Usage: $0 <remote-git-url>" >&2; exit 2; fi
if [ ! -d .git ]; then git init; fi
git add .
git commit -m "Complete ParkEase Pro course project" || true
git branch -M main
if git remote get-url origin >/dev/null 2>&1; then git remote set-url origin "$REMOTE_URL"; else git remote add origin "$REMOTE_URL"; fi
git push -u origin main

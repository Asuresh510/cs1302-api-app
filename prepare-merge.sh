#!/usr/bin/env bash
# Create the README preparation commit used by the course's merge workflow.
set -euo pipefail
case "${1-}" in
    -h|--help) echo "Usage: ./prepare-merge.sh FEATURE-BRANCH"; exit 0 ;;
    -v|--version) echo "prepare-merge.sh (cs1302-api-app 2026.fa)"; exit 0 ;;
esac
if [[ $# -ne 1 ]]; then
    echo "Usage: ./prepare-merge.sh FEATURE-BRANCH" >&2
    exit 2
fi
cd "$(dirname "$0")"
feature_branch=$1
git check-ref-format --branch "$feature_branch" >/dev/null
if [[ "$feature_branch" == main ]]; then
    echo "Choose a feature branch other than main." >&2
    exit 2
fi
git show-ref --verify --quiet "refs/heads/$feature_branch"
git show-ref --verify --quiet refs/heads/main
if [[ -n "$(git status --porcelain)" ]]; then
    echo "Commit or set aside all working-tree changes before preparing a merge." >&2
    exit 1
fi
if [[ -e "$(git rev-parse --git-path MERGE_HEAD)" || -d "$(git rev-parse --git-path rebase-merge)" || -d "$(git rev-parse --git-path rebase-apply)" ]]; then
    echo "Finish the current merge or rebase first." >&2
    exit 1
fi
git checkout main
printf '* %s\n' "$(date)" >> README.md
git add -- README.md
git commit -m "preparing to merge $feature_branch" -- README.md

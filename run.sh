#!/usr/bin/env bash
# Build and run the application or one optional driver class.
set -euo pipefail
case "${1-}" in
    -h|--help) echo "Usage: ./run.sh [fully.qualified.DriverClass]"; exit 0 ;;
    -v|--version) echo "run.sh (cs1302-api-app 2026.fa)"; exit 0 ;;
esac
if [[ $# -gt 1 ]]; then
    echo "Usage: ./run.sh [fully.qualified.DriverClass]" >&2
    exit 2
fi
driver_class=${1-cs1302.api.ApiDriver}
if [[ ! "$driver_class" =~ ^[A-Za-z_][A-Za-z_0-9]*(\.[A-Za-z_][A-Za-z_0-9]*)+$ ]]; then
    echo "Expected a fully qualified driver class name." >&2
    exit 2
fi
cd "$(dirname "$0")"
mvn -q clean compile verify
exec mvn -e -q exec:exec "-Dexec.mainClass=cs1302uga.api/$driver_class"

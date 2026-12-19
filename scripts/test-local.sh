#!/usr/bin/env bash
set -euo pipefail
echo "Checking WireMock..."
curl -fsS http://localhost:8089/__admin/mappings >/dev/null
echo "Checking backend..."
curl -fsS http://localhost:8081/api/crew/12345
echo
echo "Checking BFF..."
curl -fsS http://localhost:8080/api/crew/12345
echo

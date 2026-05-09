#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
OUT_DIR="${ROOT_DIR}/docs"
OUT_FILE="${OUT_DIR}/openapi.json"

mkdir -p "${OUT_DIR}"

if ! curl -fsS "http://localhost:8080/v3/api-docs" -o "${OUT_FILE}"; then
  echo "No se pudo obtener el OpenAPI spec desde http://localhost:8080/v3/api-docs"
  echo "Asegurate de tener la app corriendo en localhost:8080"
  exit 1
fi

echo "Swagger/OpenAPI generado en: ${OUT_FILE}"

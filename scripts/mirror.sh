#!/bin/bash
# Script de mirror automático bidireccional GitHub <-> GitLab
# Actualiza ambos repositorios para mantenerlos en sincronía

set -e

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$SCRIPT_DIR"

echo "=== Mirror automático bidirectional GitHub-GitLab ==="
echo ""

# Push to GitHub
echo "=> Subiendo a GitHub..."
if git push github 2>&1; then
    echo "  ✓ GitHub actualizado"
else
    echo "  ✗ Error al subir a GitHub"
fi

echo ""

# Push to GitLab
echo "=> Subiendo a GitLab..."
if git push glab 2>&1; then
    echo "  ✓ GitLab actualizado"
else
    echo "  ✗ Error al subir a GitLab"
fi

echo ""
echo "=== Mirror completado ==="

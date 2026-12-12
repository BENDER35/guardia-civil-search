# Guardia Civil Contact Search

Script para buscar datos de contacto y personas de referencia de la Guardia Civil.

## Available Versions

### Windows (.NET)
- Ejecutable para plataforma Windows
- Desarrollado en C# .NET
- Se ejecuta desde la línea de comandos

### Linux (Java)
- Compatible con distribuciones Linux
- Desarrollado en Java
- Requiere Java 21+ o Maven

### Python (Multiplatform)
- Versión base multiplataforma
- Requiere Python 3.8+

## Usage

```bash
# Python version
python3 guardia_civil_search.py -p madrid barcelona -f texto

# .NET version (Windows)
guardiaCivilWindows -p madrid -f json

# Java version (Linux)
java -jar guardia-civil-linux.jar -p valencia -f csv
```

## Argumentos

| Argumento | Descripción | Default |
|-----------|-------------|---------|
| `-p` / `--provincias` | Provincias a buscar | Todas |
| `-e` / `--estaciones` | Buscar estaciones en lugar de comandancias | false |
| `-f` / `--formato` | Formato de salida (json, texto, csv) | texto |
| `-o` / `--output` | Archivo de salida | Consola |

## provincias disponibles

- madrid
- barcelona
- valencia

## Output Formats

- **texto**: Formato legible con encabezados y personas de referencia
- **json**: Estructura JSON completa
- **csv**: Formato separador por comas

<!-- PLATAFORMAS:INICIO -->
## Plataformas: Windows · Android (APK) · Termux y espejo GitHub <-> GitLab

| Plataforma | Versión en este repo | Uso |
|---|---|---|
| Linux | Programa principal del repo (`ver README`) | Ejecuta el programa como indica el README principal |
| Windows | `windows/guardia-civil-search.cmd` / `windows/guardia-civil-search.ps1` | `powershell -ExecutionPolicy Bypass -File windows\guardia-civil-search.ps1 --list` · `windows\guardia-civil-search.cmd` |
| Android (APK) | `android/guardia-civil-search.apk` (WebView + puente a Termux) | Instala el APK y pulsa «Ejecutar en Termux» (requiere Termux de F-Droid) |
| Termux | `termux/guardia-civil-search.sh` | `bash termux/guardia-civil-search.sh --install` · `bash termux/guardia-civil-search.sh --list` · `bash termux/guardia-civil-search.sh --run 1` |

- **Espejo bidireccional automático:** GitHub: https://github.com/BENDER35/guardia-civil-search · GitLab: https://gitlab.com/BENDER_5000/guardia-civil-search
- GitLab → GitHub: *push mirror* nativo de GitLab (Settings → Repository → Mirroring) + respaldo `mirror-pull-gitlab.yml`.
- GitHub → GitLab: workflow `mirror-to-gitlab.yml` + `scripts/mirror.sh --to gitlab` (sin `--force`; si diverge, avisa).
- Verificar sin escribir: `bash scripts/mirror.sh --to gitlab --verify` y `bash scripts/mirror.sh --to github --verify`.
- Detalle completo y comandos de compilación: [`PLATAFORMAS.md`](PLATAFORMAS.md).
<!-- PLATAFORMAS:FIN -->

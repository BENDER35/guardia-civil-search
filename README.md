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
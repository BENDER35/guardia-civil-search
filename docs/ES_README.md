# Búsqueda de Datos de la Guardia Civil

Script para buscar los datos de contacto y personas de referencia de la Guardia Civil.

## Versiones Disponibles

### Windows (.NET)
- Ejecutable para plataforma Windows
- Desarrollado en C# .NET
- Se ejecuta desde la línea de comandos

### Linux (Java)
- Compatible con distribuciones Linux
- Desarrollado en Java
- Requiere Java 21+ o Maven

### Python (Multiplataforma)
- Versión base multiplataforma
- Requiere Python 3.8+

## Uso

```bash
# Versión Python
python3 guardia_civil_search.py -p madrid barcelona -f texto

# Versión .NET (Windows)
guardiaCivilWindows -p madrid -f json

# Versión Java (Linux)
java -jar guardia-civil-linux.jar -p valencia -f csv
```

## Argumentos

| Argumento | Descripción | Default |
|-----------|-------------|---------|
| `-p` / `--provincias` | Provincias a buscar | Todas |
| `-e` / `--estaciones` | Buscar estaciones en lugar de comandancias | false |
| `-f` / `--formato` | Formato de salida (json, texto, csv) | texto |
| `-o` / `--output` | Archivo de salida | Consola |

## Provincias Disponibles

- madrid
- barcelona
- valencia

## Formatos de Salida

- **texto**: Formato legible con encabezados y personas de referencia
- **json**: Estructura JSON completa
- **csv**: Formato separador por comas
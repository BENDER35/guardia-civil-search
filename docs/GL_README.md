# Búsqueda de Datos de la Guardia Civil

Script pa busqueda d'atención al usuariu y persones de referencia de la Guardia Civil.

## Versiones Available

### Windows (.NET)
- Pa plataforma Windows
- Desarrolláu en C# .NET
- Executar dende la llinia de comandos

### Linux (Java)
- Pa distribuciones de Linux
- Desarrolláu en Java
- Requiere Java 21+ o Maven

### Python (Multipaletaforma)
- Versión base multipaletaforma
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

| Argumentu | Descripción | Predetermináu |
|-----------|-------------|---------------|
| `-p` / `--provincias` | Provinces a buscar | Tantas |
| `-e` / `--estaciones` | Buscar estaciones enllugar de comandancies | Falso |
| `-f` / `--formatu` | Formatu de salida (json, textru, csv) | textru |
| `-o` / `--output` | Fitxer de salida | Consola |

## Provinces disponibles

- madrid
- barcelona
- valencia

## Formatu de salida

- **textru**: Formatu llectura cola cabeceres y persones de referencia
- **json**: Estructura JSON completa
- **csv**: Formatu separáu pola coma
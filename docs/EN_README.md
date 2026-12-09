# Guardia Civil Contact Search

Script to search for Guardia Civil contact data and reference persons.

## Available Versions

### Windows (.NET)
- Windows executable platform
- Developed in C# .NET
- Run from command line

### Linux (Java)
- Compatible with Linux distributions
- Developed in Java
- Requires Java 21+ or Maven

### Python (Multiplatform)
- Base multiplatform version
- Requires Python 3.8+

## Usage

```bash
# Python version
python3 guardia_civil_search.py -p madrid barcelona -f texto

# .NET version (Windows)
guardiaCivilWindows -p madrid -f json

# Java version (Linux)
java -jar guardia-civil-linux.jar -p valencia -f csv
```

## Arguments

| Argument | Description | Default |
|----------|-------------|---------|
| `-p` / `--provinces` | Provinces to search | All |
| `-e` / `--stations` | Search stations instead of commands | false |
| `-f` / `--format` | Output format (json, text, csv) | text |
| `-o` / `--output` | Output file | Console |

## Available Provinces

- madrid
- barcelona
- valencia

## Output Formats

- **text**: Readable format with headers and reference persons
- **json**: Full JSON structure
- **csv**: Comma-separated format
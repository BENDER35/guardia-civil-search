# Guardia Civil Txokoari Prestabidea

Guardia Civilarenkontaktu data eta referentzi-zenbakiak bilatzeko script.

## Hasierako Ergónbukiak

### Windows (.NET)
- Windows-eko ejecuta-bistua
- C# .NET-ren eta-programatua
- Leitxerako-linea komandoanjalan

### Linux (Java)
- Linux-distribusionentik compatibidea
- Java-ren eta-programatua
- Java 21 edo Maven beharrokoa

### Python (Multilplatako)
- Multilplatako bidea-harri
- Python 3.8+ beharrakoa

## Gametzea

```bash
# Python-ren erlazioa
python3 guardia_civil_search.py -p madrid barcelona -f texto

# .NET-ren erlazioa (Windows)
guardiaCivilWindows -p madrid -f json

# Java-ren erlazioa (Linux)
java -jar guardia-civil-linux.jar -p valencia -f csv
```

## Argitalpenak

| Argitalpen Deskribapena | Barkiera | Default |
|-------------------------|----------|---------|
| `-p` / `--provinces` | Probinak bilatzeko | Zenbaki-batzetan |
| `-e` / `--stations` | Estazioak bilatzeko, komandak burutik | false |
| `-f` / `--format` | Arratsalde-ilara (json, text, csv) | text |
| `-o` / `--output` | Arrastelia | Konsola |

## Probinak Azkenak

- madrid
- barcelona
- valencia

## Arratsalde-ilarrak

- **text**: Lagungarrégetuta artxiboa eta referentzi-zenbakiak arte
- **json**: JSON arte-beste-engo kopurua
- **csv**: Komma-buruz definitutako formatua
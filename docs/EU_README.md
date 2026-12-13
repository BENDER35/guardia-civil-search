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

---

## Lege-oharra

- **Izaki ez-ofiziala:** Proiektu hau herritarren ekimen informatiboa da, eta ez du loturarik datuak biltzen diren administrazio, erakunde edo enpresarekin. Ez da arreta edo tramiteetarako bide ofizial bat.
- **Egiazintasuna eta eguneratzea:** Datuak iturri publiko eta ofizialetatik datoz, hala adierazita dagoenean, baina akatsak izan ditzakete edo eguneratu gabe gelditu daitezke aurretiko abisurik gabe. Egiaztatu informazioa beti iturri ofizialean, erabilera ofizial edo garrantzitsuren aurretik.
- **Datu pertsonalak:** Harremanetarako datu publikoak bakarrik sartzen dira (kargu publikoak, zentralitako eta zerbitzuetako telefonoak, eta erakunde-webguneak). Kaltetutako pertsona bazara eta zure datuen zuzenketa, eguneratzea edo ezabatzea eskatu nahi baduzu, ireki *issue* bat biltegi honetan edo jarri harremanetan proiektuaren titularrarekin. Tratamendua (EB) 2016/679 Erregelamenduaren (DBEO/GDPR) eta 3/2018 Lege Organikoaren (LOPDGDD) arabera egiten da.
- **Jabetza intelektuala eta berrerabilpena:** Kodea `LICENSE` fitxategian adierazitako lizentziaren babesean banatzen da, halakorik badago. Hirugarrenen datuak eta edukiak dagozkien titularrenak dira, eta iturri bakoitzak argitaratutako baldintzak errespetatuz berrerabili behar dira (adibidez, open data baldintzak edo ODbL lizentzia, hala dagokionean).
- **Erantzukizuna:** Egilea ez da informazioaren erabileraz, horretan oinarritutako erabakietatik sortutako kalteez, ezta estekatutako guneetako edukiez ere erantzule egiten. Proiektu hau erabiltzeak lege-oharra onartzea dakar.
- **Larrialdiak eta curriculumak bidaltzea:** Ez erabili direktorio honetako telefonoak, helbide elektronikoak ezta helbideak ere larrialdietarako edo erakunderen edo enpresaren giza baliabideen sailera zure curriculuma bidaltzeko. Larrialdi-kasu batean deitu 112 zenbakira edo jarri harremanetan zuzenean dagokion zerbitzu ofizialarekin, eta zure curriculuma bidaltzeko erabili erakunde edo enpresa bakoitzaren lan-kanal ofizialak bakarrik. Proiektu hau informazio-direktorio bat baino ez da, eta ez da arreta, izapide edo langileen hautaketarako bide ofizial bat.

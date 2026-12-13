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

---

## Aviso legal

- **Carácter non oficial:** Este proxecto é unha iniciativa cidadá e informativa, sen vinculación coa administración, organismo ou empresa da que se recollen os datos. Non é unha canle oficial de atención nin de tramitación.
- **Veracidade e actualización:** Os datos proceden de fontes públicas e oficiais cando así se indica, pero poden conter erros ou quedar desactualizados sen previo aviso. Verifica sempre a información na fonte oficial antes de calquera uso oficial ou relevante.
- **Datos persoais:** Só se inclúen datos de contacto públicos (cargos, teléfonos de centraliña/servizos e webs institucionais). Se es unha persoa afectada e queres solicitar a corrección, actualización ou eliminación dos teus datos, abre unha *issue* neste repositorio ou contacta coa persoa titular do proxecto. O tratamento realízase conforme ao Regulamento (UE) 2016/679 (RGPD) e á Lei Orgánica 3/2018 (LOPDGDD).
- **Propiedade intelectual e reutilización:** O código distribúese baixo a licenza indicada en `LICENSE`, se existe. Os datos e contidos de terceiros pertencen aos seus respectivos titulares e deben reutilizarse respectando as condicións publicadas por cada fonte (por exemplo, termos de *open data* ou licenza ODbL cando proceda).
- **Responsabilidade:** A persoa autora non responde do uso que se faga da información nin dos danos derivados de decisións tomadas baseándose nela, nin dos contidos dos sitios enlazados. O uso deste proxecto implica aceptar este aviso.
- **Emerxencias e envío de currículums:** Non utilices os teléfonos, correos electrónicos nin enderezos deste directorio para casos de emerxencia nin para enviar o teu currículum ao departamento de recursos humanos de ningún organismo nin empresa. Nun caso de emerxencia chama ao 112 ou contacta directamente co servizo oficial correspondente, e para enviar o teu currículum utiliza unicamente as canles oficiais de emprego de cada organismo ou empresa. Este proxecto é só un directorio informativo e non é unha canle oficial de atención, tramitación nin selección de persoal.

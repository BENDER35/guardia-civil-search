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

---

## Aviso legal

- **Carácter no oficial:** Este proyecto es una iniciativa ciudadana e informativa, sin vinculación con la administración, organismo o empresa cuyos datos se recopilan. No es un canal oficial de atención ni de tramitación.
- **Veracidad y actualización:** Los datos proceden de fuentes públicas y oficiales cuando así se indica, pero pueden contener errores o quedar desactualizados sin previo aviso. Verifica siempre la información en la fuente oficial antes de cualquier uso oficial o relevante.
- **Datos personales:** Solo se incluyen datos de contacto públicos (cargos, teléfonos de centralita/servicios y webs institucionales). Si eres una persona afectada y quieres solicitar la corrección, actualización o eliminación de tus datos, abre un *issue* en este repositorio o contacta con la persona titular del proyecto. El tratamiento se realiza conforme al Reglamento (UE) 2016/679 (RGPD) y la Ley Orgánica 3/2018 (LOPDGDD).
- **Propiedad intelectual y reutilización:** El código se distribuye bajo la licencia indicada en `LICENSE`, si existe. Los datos y contenidos de terceros pertenecen a sus respectivos titulares y deben reutilizarse respetando las condiciones publicadas por cada fuente (por ejemplo, términos de *open data* o licencia ODbL cuando proceda).
- **Responsabilidad:** La persona autora no responde del uso que se haga de la información ni de los daños derivados de decisiones tomadas basándose en ella, ni de los contenidos de los sitios enlazados. El uso de este proyecto implica aceptar este aviso.
- **Emergencias y envío de currículums:** No utilices los teléfonos, correos electrónicos ni direcciones de este directorio para casos de emergencia ni para enviar tu currículum al departamento de recursos humanos de ningún organismo o empresa. En caso de emergencia llama al 112 o contacta directamente con el servicio oficial correspondiente, y para enviar tu currículum utiliza únicamente los canales oficiales de empleo de cada organismo o empresa. Este proyecto es solo un directorio informativo y no es un canal oficial de atención, tramitación ni selección de personal.

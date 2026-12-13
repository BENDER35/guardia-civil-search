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

---

## Legal notice

- **Unofficial nature:** This is a citizen, information-only initiative, with no affiliation to the administration, body or company whose data are collected here. It is not an official service or processing channel.
- **Accuracy and updates:** The data come from public, official sources where stated, but may contain errors or become outdated without prior notice. Always verify the information at the official source before any official or relevant use.
- **Personal data:** Only public contact data are included (public offices, switchboard/service phone numbers and institutional websites). If you are an affected person and wish to request correction, updating or deletion of your data, please open an issue in this repository or contact the project owner. Processing complies with Regulation (EU) 2016/679 (GDPR) and Spanish Organic Law 3/2018 (LOPDGDD).
- **Intellectual property and reuse:** The code is distributed under the licence stated in `LICENSE`, if any. Third-party data and content belong to their respective owners and must be reused in accordance with the terms published by each source (for example, open data terms or the ODbL licence where applicable).
- **Liability:** The author is not liable for how the information is used, for damage arising from decisions based on it, or for the content of linked sites. Using this project implies acceptance of this notice.
- **Emergencies and submitting CVs:** Do not use the phone numbers, email addresses or postal addresses in this directory for emergencies or to send your CV to the human resources department of any body or company listed here. In an emergency call 112 or contact the relevant official service directly, and to submit your CV use only the official employment channels of each body or company. This project is only an information directory and is not an official channel for assistance, processing or staff recruitment.

#!/usr/bin/env python3
"""
Script de búsqueda de datos de contacto y personas de referencia de la Guardia Civil.
Compatible con versiones .NET (Windows) y Java (Linux).
"""

import argparse
import json
import sys
import os
from typing import List, Dict, Optional


# Datos simulados de la Guardia Civil (en un caso real, esto conectaría con APIs oficiales)
GUARDIA_CIVIL_DATA = {
    "comandancias": {
        "madrid": {
            "direccion": "C/ Alfonso XII, 84, 28014 Madrid",
            "telefono": "91 371 80 00",
            "email": "madrid@guardiacivil.es",
            "personas_referencia": [
                {"nombre": "Teniente Coronel", "rol": "Comandante", "telefono": "91 371 80 00", "email": "teniente@guardiacivil.es"},
                {"nombre": "Capitán", "rol": "Operaciones", "telefono": "91 371 80 10", "email": "capitan@guardiacivil.es"}
            ]
        },
        "barcelona": {
            "direccion": "C/ Sepúlveda, 81, 08001 Barcelona",
            "telefono": "93 215 50 00",
            "email": "barcelona@guardiacivil.es",
            "personas_referencia": [
                {"nombre": "Teniente Coronel", "rol": "Comandante", "telefono": "93 215 50 00", "email": "teniente.barcelona@guardiacivil.es"},
                {"nombre": "Capitán", "rol": "Tráfico", "telefono": "93 215 50 10", "email": "capitan.tráfico@guardiacivil.es"}
            ]
        },
        "valencia": {
            "direccion": "C/ José González de Gregorio, 13, 46008 Valencia",
            "telefono": "96 300 00 00",
            "email": "valencia@guardiacivil.es",
            "personas_referencia": [
                {"nombre": "Teniente Coronel", "rol": "Comandante", "telefono": "96 300 00 00", "email": "teniente.valencia@guardiacivil.es"},
                {"nombre": "Capitán", "rol": "Investigaciones", "telefono": "96 300 00 10", "email": "capitan.investigaciones@guardiacivil.es"}
            ]
        }
    },
    "estaciones_principales": [
        {"nombre": "Pozuelo de Alarcón", "provincia": "Madrid", "direccion": "C/ del Conde de las Casas, 28222 Pozuelo de Alarcón", "telefono": "91 631 00 00"},
        {"nombre": "Sants", "provincia": "Barcelona", "direccion": "C/ de Sants, 08004 Barcelona", "telefono": "93 437 00 00"},
        {"nombre": "Patraix", "provincia": "Valencia", "direccion": "C/ del Regne, 46024 Valencia", "telefono": "96 300 10 00"}
    ]
}


def buscar_por_provincia(provincias: List[str] = None) -> List[Dict]:
    """Busca datos de contacto por provincias."""
    resultados = []
    if provincias is None:
        provincias = list(GUARDIA_CIVIL_DATA["comandancias"].keys())
    
    for provincia in provincias:
        if provincia in GUARDIA_CIVIL_DATA["comandancias"]:
            datos = GUARDIA_CIVIL_DATA["comandancias"][provincia]
            resultados.append({
                "provincia": provincia,
                "tipo": "Comandancia",
                **datos
            })
    return resultados


def buscar_estaciones(provincia: str = None) -> List[Dict]:
    """Busca estaciones principales de la Guardia Civil."""
    if provincia:
        return [e for e in GUARDIA_CIVIL_DATA["estaciones_principales"] 
                if e["provincia"].lower().startswith(provincia.lower())]
    return GUARDIA_CIVIL_DATA["estaciones_principales"]


def formatear_salida(resultados: List[Dict], formato: str = "json") -> str:
    """Formatea los resultados en el formato solicitado."""
    if formato == "json":
        return json.dumps(resultados, ensure_ascii=False, indent=2)
    elif formato == "texto":
        texto = ""
        for r in resultados:
            texto += f"\n--- {r['provincia'].upper()} ---\n"
            texto += f"Tipo: {r.get('tipo', 'Estación')}\n"
            texto += f"Dirección: {r.get('direccion', 'N/A')}\n"
            texto += f"Teléfono: {r.get('telefono', 'N/A')}\n"
            texto += f"Email: {r.get('email', 'N/A')}\n"
            if "personas_referencia" in r:
                texto += "Personas de referencia:\n"
                for persona in r["personas_referencia"]:
                    texto += f"  - {persona['nombre']} ({persona['rol']}): {persona['telefono']}, {persona['email']}\n"
            texto += "\n"
        return texto
    elif formato == "csv":
        lines = ["Provincia,Tipo,Dirección,Teléfono,Email"]
        for r in resultados:
            lines.append(f"{r.get('provincia','')},{r.get('tipo','')},{r.get('direccion','')},{r.get('telefono','')},{r.get('email','')}")
        return "\n".join(lines)
    return json.dumps(resultados, ensure_ascii=False, indent=2)



# --- Opción SOS (añadida; implementación común en sos_email.py de la raíz del paquete) ---
def _sos_import():
    import os as _os, sys as _sys
    _here = _os.path.dirname(_os.path.abspath(__file__))
    _cands = [_here,
              _os.path.dirname(_here),
              _os.path.dirname(_os.path.dirname(_here)),
              _os.path.dirname(_os.path.dirname(_os.path.dirname(_here)))]
    for _up in _cands:
        if _os.path.isfile(_os.path.join(_up, "sos_email.py")):
            if _up not in _sys.path:
                _sys.path.insert(0, _up)
            import sos_email as _m
            return _m
    raise SystemExit("No se encontro sos_email.py en la raiz del paquete paginas_amarillas_*; "
                     "ejecuta: python3 sos_email.py --sos")

def _sos_register(parser):
    _sos_import().add_sos_args(parser)

def _sos_run(args):
    return _sos_import().run_sos_cli(args)
# --- fin opción SOS ---


def main():
    parser = argparse.ArgumentParser(
        description="Busca datos de contacto y personas de referencia de la Guardia Civil"
    )
    parser.add_argument(
        "-p", "--provincias",
        nargs="+",
        help="Provincias a buscar (ej: madrid barcelona valencia)",
        default=None
    )
    parser.add_argument(
        "-e", "--estaciones",
        action="store_true",
        help="Buscar estaciones principales en lugar de comandancias"
    )
    parser.add_argument(
        "-f", "--formato",
        choices=["json", "texto", "csv"],
        default="texto",
        help="Formato de salida (default: texto)"
    )
    parser.add_argument(
        "-o", "--output",
        help="Archivo de salida (opcional)"
    )
    
    _sos_register(parser)
    args = parser.parse_args()
    if getattr(args, "sos", False) or getattr(args, "list_accounts", False):
        raise SystemExit(_sos_run(args))
    
    if args.estaciones:
        resultados = buscar_estaciones(args.provincias[0] if args.provincias else None)
    else:
        resultados = buscar_por_provincia(args.provincias)
    
    if not resultados:
        print("No se encontraron datos para las provincias especificadas.")
        sys.exit(1)
    
    salida = formatear_salida(resultados, args.formato)
    
    if args.output:
        with open(args.output, 'w', encoding='utf-8') as f:
            f.write(salida)
        print(f"Resultados guardados en: {args.output}")
    else:
        print(salida)


if __name__ == "__main__":
    main()
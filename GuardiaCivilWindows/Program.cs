using System;
using System.Collections.Generic;
using System.Text;
using System.Text.Json;
using System.Text.Json.Serialization;

namespace GuardiaCivilWindows;

class Program
{
    // Datos simulados de la Guardia Civil (en un caso real, esto conectaría con APIs oficiales)
    static readonly Dictionary<string, ComandanciaInfo> comandancias = new()
    {
        ["madrid"] = new ComandanciaInfo(
            "C/ Alfonso XII, 84, 28014 Madrid",
            "91 371 80 00",
            "madrid@guardiacivil.es",
            new List<PersonaInfo>
            {
                new("Teniente Coronel", "Comandante", "91 371 80 00", "teniente@guardiacivil.es"),
                new("Capitán", "Operaciones", "91 371 80 10", "capitan@guardiacivil.es")
            }
        ),
        ["barcelona"] = new ComandanciaInfo(
            "C/ Sepúlveda, 81, 08001 Barcelona",
            "93 215 50 00",
            "barcelona@guardiacivil.es",
            new List<PersonaInfo>
            {
                new("Teniente Coronel", "Comandante", "93 215 50 00", "teniente.barcelona@guardiacivil.es"),
                new("Capitán", "Tráfico", "93 215 50 10", "capitan.tráfico@guardiacivil.es")
            }
        ),
        ["valencia"] = new ComandanciaInfo(
            "C/ José González de Gregorio, 13, 46008 Valencia",
            "96 300 00 00",
            "valencia@guardiacivil.es",
            new List<PersonaInfo>
            {
                new("Teniente Coronel", "Comandante", "96 300 00 00", "teniente.valencia@guardiacivil.es"),
                new("Capitán", "Investigaciones", "96 300 00 10", "capitan.investigaciones@guardiacivil.es")
            }
        )
    };

    static readonly List<EstacionInfo> estacionesPrincipales = new()
    {
        new("Pozuelo de Alarcón", "Madrid", "C/ del Conde de las Casas, 28222 Pozuelo de Alarcón", "91 631 00 00"),
        new("Sants", "Barcelona", "C/ de Sants, 08004 Barcelona", "93 437 00 00"),
        new("Patraix", "Valencia", "C/ del Regne, 46024 Valencia", "96 300 10 00")
    };

    record PersonaInfo(string Nombre, string Rol, string Telefono, string Email);
    record ComandanciaInfo(string Direccion, string Telefono, string Email, List<PersonaInfo> PersonasReferencia);
    record EstacionInfo(string Nombre, string Provincia, string Direccion, string Telefono);

    static int Main(string[] args)
    {
        var provincias = new List<string>();
        bool estaciones = false;
        string formato = "texto";
        string? output = null;

        int i = 0;
        while (i < args.Length)
        {
            if (args[i] == "-p" && i + 1 < args.Length)
            {
                while (i + 1 < args.Length && !args[i + 1].StartsWith("-"))
                {
                    provincias.Add(args[++i]);
                }
            }
            else if (args[i] == "-e")
            {
                estaciones = true;
            }
            else if (args[i] == "-f" && i + 1 < args.Length)
            {
                formato = args[++i];
            }
            else if (args[i] == "-o" && i + 1 < args.Length)
            {
                output = args[++i];
            }
            i++;
        }

        List<object> resultados = new();
        if (estaciones)
        {
            if (provincias.Count == 0)
                resultados = estacionesPrincipales.Cast<object>().ToList();
            else
                resultados = estacionesPrincipales
                    .Where(e => provincias.Contains(e.Provincia, StringComparer.OrdinalIgnoreCase))
                    .Cast<object>().ToList();
        }
        else
        {
            if (provincias.Count == 0)
            {
                foreach (var (prov, c) in comandancias)
                {
                    resultados.Add(new Dictionary<string, object>
                    {
                        ["Provincia"] = prov,
                        ["Tipo"] = "Comandancia",
                        ["Direccion"] = c.Direccion,
                        ["Telefono"] = c.Telefono,
                        ["Email"] = c.Email,
                        ["PersonasReferencia"] = c.PersonasReferencia.ConvertAll(p => new Dictionary<string, string>
                        {
                            ["Nombre"] = p.Nombre,
                            ["Rol"] = p.Rol,
                            ["Telefono"] = p.Telefono,
                            ["Email"] = p.Email
                        })
                    });
                }
            }
            else
            {
                foreach (var prov in provincias)
                {
                    if (comandancias.TryGetValue(prov, out var c))
                    {
                        resultados.Add(new Dictionary<string, object>
                        {
                            ["Provincia"] = prov,
                            ["Tipo"] = "Comandancia",
                            ["Direccion"] = c.Direccion,
                            ["Telefono"] = c.Telefono,
                            ["Email"] = c.Email,
                            ["PersonasReferencia"] = c.PersonasReferencia.ConvertAll(p => new Dictionary<string, string>
                            {
                                ["Nombre"] = p.Nombre,
                                ["Rol"] = p.Rol,
                                ["Telefono"] = p.Telefono,
                                ["Email"] = p.Email
                            })
                        });
                    }
                }
            }
        }

        string salida;
        if (formato == "json")
        {
            salida = JsonSerializer.Serialize(resultados, new JsonSerializerOptions
            {
                WriteIndented = true,
                DefaultIgnoreCondition = JsonIgnoreCondition.Never
            });
        }
        else if (formato == "csv")
        {
            var sb = new StringBuilder();
            sb.AppendLine("Provincia,Tipo,Dirección,Teléfono,Email");
            foreach (var r in resultados)
            {
                var obj = r as Dictionary<string, object>;
                string prov = obj?.ContainsKey("Provincia") == true ? obj["Provincia"]?.ToString() ?? "" : "";
                string tipo = obj?.ContainsKey("Tipo") == true ? obj["Tipo"]?.ToString() ?? "" : "";
                string dir = obj?.ContainsKey("Direccion") == true ? obj["Direccion"]?.ToString() ?? "" : "";
                string tel = obj?.ContainsKey("Telefono") == true ? obj["Telefono"]?.ToString() ?? "" : "";
                string eml = obj?.ContainsKey("Email") == true ? obj["Email"]?.ToString() ?? "" : "";
                sb.AppendLine($"{prov},{tipo},{dir},{tel},{eml}");
            }
            salida = sb.ToString();
        }
        else
        {
            var sb = new StringBuilder();
            foreach (var r in resultados)
            {
                var obj = r as Dictionary<string, object>;
                string prov = obj?.ContainsKey("Provincia") == true ? obj["Provincia"]?.ToString() ?? "" : "";
                string tipo = obj?.ContainsKey("Tipo") == true ? obj["Tipo"]?.ToString() ?? "" : "";
                string dir = obj?.ContainsKey("Direccion") == true ? obj["Direccion"]?.ToString() ?? "" : "";
                string tel = obj?.ContainsKey("Telefono") == true ? obj["Telefono"]?.ToString() ?? "" : "";
                string eml = obj?.ContainsKey("Email") == true ? obj["Email"]?.ToString() ?? "" : "";
                sb.AppendLine($"\n--- {prov.ToUpper()} ---");
                sb.AppendLine($"Tipo: {tipo}");
                sb.AppendLine($"Dirección: {dir}");
                sb.AppendLine($"Teléfono: {tel}");
                sb.AppendLine($"Email: {eml}");
                if (obj?.ContainsKey("PersonasReferencia") == true)
                {
                    sb.AppendLine("Personas de referencia:");
                    var personas = obj["PersonasReferencia"] as List<Dictionary<string, string>>;
                    if (personas != null)
                    {
                        foreach (var p in personas)
                        {
                            var pd = p as Dictionary<string, string>;
                            string pNombre = pd?.ContainsKey("Nombre") == true ? pd["Nombre"] : "";
                            string protipo = pd?.ContainsKey("Rol") == true ? pd["Rol"] : "";
                            string pTel = pd?.ContainsKey("Telefono") == true ? pd["Telefono"] : "";
                            string pEmail = pd?.ContainsKey("Email") == true ? pd["Email"] : "";
                            sb.AppendLine($"  - {pNombre} ({protipo}): {pTel}, {pEmail}");
                        }
                    }
                }
                sb.AppendLine("\n");
            }
            salida = sb.ToString();
        }

        if (!string.IsNullOrEmpty(output))
        {
            File.WriteAllText(output, salida, System.Text.Encoding.UTF8);
            Console.WriteLine($"Resultados guardados en: {output}");
        }
        else
        {
            Console.Write(salida);
        }

        return 0;
    }
}
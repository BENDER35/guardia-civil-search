package guardiacivil;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.*;
import java.util.*;

/**
 * Buscador de datos de contacto y personas de referencia de la Guardia Civil.
 * Versión para Linux (Java).
 */
public class GuardiaCivilSearch {

    // Datos simulados de la Guardia Civil (en un caso real, esto conectaría con APIs oficiales)
    private static final Map<String, ComandanciaData> COMANDANCIAS = new HashMap<>();
    private static final List<EstacionData> ESTACIONES_PRINCIPALES = new ArrayList<>();

    static {
        // Inicializar comandancias
        COMANDANCIAS.put("madrid", new ComandanciaData(
                "C/ Alfonso XII, 84, 28014 Madrid",
                "91 371 80 00",
                "madrid@guardiacivil.es",
                Arrays.asList(
                        new PersonaReferencia("Teniente Coronel", "Comandante", "91 371 80 00", "teniente@guardiacivil.es"),
                        new PersonaReferencia("Capitán", "Operaciones", "91 371 80 10", "capitan@guardiacivil.es")
                )
        ));

        COMANDANCIAS.put("barcelona", new ComandanciaData(
                "C/ Sepúlveda, 81, 08001 Barcelona",
                "93 215 50 00",
                "barcelona@guardiacivil.es",
                Arrays.asList(
                        new PersonaReferencia("Teniente Coronel", "Comandante", "93 215 50 00", "teniente.barcelona@guardiacivil.es"),
                        new PersonaReferencia("Capitán", "Tráfico", "93 215 50 10", "capitan.tráfico@guardiacivil.es")
                )
        ));

        COMANDANCIAS.put("valencia", new ComandanciaData(
                "C/ José González de Gregorio, 13, 46008 Valencia",
                "96 300 00 00",
                "valencia@guardiacivil.es",
                Arrays.asList(
                        new PersonaReferencia("Teniente Coronel", "Comandante", "96 300 00 00", "teniente.valencia@guardiacivil.es"),
                        new PersonaReferencia("Capitán", "Investigaciones", "96 300 00 10", "capitan.investigaciones@guardiacivil.es")
                )
        ));

        // Inicializar estaciones principales
        ESTACIONES_PRINCIPALES.add(new EstacionData("Pozuelo de Alarcón", "Madrid",
                "C/ del Conde de las Casas, 28222 Pozuelo de Alarcón", "91 631 00 00"));
        ESTACIONES_PRINCIPALES.add(new EstacionData("Sants", "Barcelona",
                "C/ de Sants, 08004 Barcelona", "93 437 00 00"));
        ESTACIONES_PRINCIPALES.add(new EstacionData("Patraix", "Valencia",
                "C/ del Regne, 46024 Valencia", "96 300 10 00"));
    }

    // Registros (records) para datos inmutables
    public record PersonaReferencia(String nombre, String rol, String telefono, String email) {}
    public record ComandanciaData(String direccion, String telefono, String email, List<PersonaReferencia> personasReferencia) {}
    public record EstacionData(String nombre, String provincia, String direccion, String telefono) {}

    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static void main(String[] args) {
        List<String> provincias = new ArrayList<>();
        boolean estaciones = false;
        String formato = "texto";
        String output = null;

        // Parseo manual de argumentos
        int i = 0;
        while (i < args.length) {
            switch (args[i]) {
                case "-p":
                    while (i + 1 < args.length && !args[i + 1].startsWith("-")) {
                        provincias.add(args[++i]);
                    }
                    break;
                case "-e":
                    estaciones = true;
                    break;
                case "-f":
                    if (i + 1 < args.length) formato = args[++i];
                    break;
                case "-o":
                    if (i + 1 < args.length) output = args[++i];
                    break;
                default:
                    System.err.println("Argumento desconocido: " + args[i]);
                    System.exit(1);
            }
            i++;
        }

        List<Map<String, Object>> resultados = new ArrayList<>();
        if (estaciones) {
            if (provincias.isEmpty()) {
                for (EstacionData e : ESTACIONES_PRINCIPALES) {
                    Map<String, Object> m = new LinkedHashMap<>();
                    m.put("nombre", e.nombre());
                    m.put("provincia", e.provincia());
                    m.put("direccion", e.direccion());
                    m.put("telefono", e.telefono());
                    resultados.add(m);
                }
            } else {
                for (EstacionData e : ESTACIONES_PRINCIPALES) {
                    if (provincias.contains(e.provincia())) {
                        Map<String, Object> m = new LinkedHashMap<>();
                        m.put("nombre", e.nombre());
                        m.put("provincia", e.provincia());
                        m.put("direccion", e.direccion());
                        m.put("telefono", e.telefono());
                        resultados.add(m);
                    }
                }
            }
        } else {
            if (provincias.isEmpty()) {
                for (var entry : COMANDANCIAS.entrySet()) {
                    String prov = entry.getKey();
                    ComandanciaData d = entry.getValue();
                    Map<String, Object> m = new LinkedHashMap<>();
                    m.put("provincia", prov);
                    m.put("tipo", "Comandancia");
                    m.put("direccion", d.direccion());
                    m.put("telefono", d.telefono());
                    m.put("email", d.email());
                    List<Map<String, Object>> refs = new ArrayList<>();
                    for (PersonaReferencia p : d.personasReferencia()) {
                        Map<String, Object> r = new LinkedHashMap<>();
                        r.put("nombre", p.nombre());
                        r.put("rol", p.rol());
                        r.put("telefono", p.telefono());
                        r.put("email", p.email());
                        refs.add(r);
                    }
                    m.put("personasReferencia", refs);
                    resultados.add(m);
                }
            } else {
                for (String prov : provincias) {
                    if (COMANDANCIAS.containsKey(prov)) {
                        ComandanciaData d = COMANDANCIAS.get(prov);
                        Map<String, Object> m = new LinkedHashMap<>();
                        m.put("provincia", prov);
                        m.put("tipo", "Comandancia");
                        m.put("direccion", d.direccion());
                        m.put("telefono", d.telefono());
                        m.put("email", d.email());
                        List<Map<String, Object>> refs = new ArrayList<>();
                        for (PersonaReferencia p : d.personasReferencia()) {
                            Map<String, Object> r = new LinkedHashMap<>();
                            r.put("nombre", p.nombre());
                            r.put("rol", p.rol());
                            r.put("telefono", p.telefono());
                            r.put("email", p.email());
                            refs.add(r);
                        }
                        m.put("personasReferencia", refs);
                        resultados.add(m);
                    }
                }
            }
        }

        try {
            String salida;
            if (formato.equals("json")) {
                salida = MAPPER.writerWithDefaultPrettyPrinter().writeValueAsString(resultados);
            } else if (formato.equals("csv")) {
                StringBuilder sb = new StringBuilder();
                sb.append("Provincia,Tipo,Dirección,Teléfono,Email\n");
                for (Map<String, Object> r : resultados) {
                    sb.append(r.getOrDefault("provincia", "")).append(",")
                      .append(r.getOrDefault("tipo", "")).append(",")
                      .append(r.getOrDefault("direccion", "")).append(",")
                      .append(r.getOrDefault("telefono", "")).append(",")
                      .append(r.getOrDefault("email", "")).append("\n");
                }
                salida = sb.toString();
            } else { // texto
                StringBuilder sb = new StringBuilder();
                for (Map<String, Object> r : resultados) {
                    sb.append("\n--- ").append(r.getOrDefault("provincia", "").toString().toUpperCase()).append(" ---\n");
                    sb.append("Tipo: ").append(r.getOrDefault("tipo", "N/A")).append("\n");
                    sb.append("Dirección: ").append(r.getOrDefault("direccion", "N/A")).append("\n");
                    sb.append("Teléfono: ").append(r.getOrDefault("telefono", "N/A")).append("\n");
                    sb.append("Email: ").append(r.getOrDefault("email", "N/A")).append("\n");
                    @SuppressWarnings("unchecked")
                    List<Map<String, Object>> refs = (List<Map<String, Object>>) r.getOrDefault("personasReferencia", Collections.emptyList());
                    if (!refs.isEmpty()) {
                        sb.append("Personas de referencia:\n");
                        for (Map<String, Object> p : refs) {
                            sb.append("  - ").append(p.getOrDefault("nombre", "")).append(" (")
                              .append(p.getOrDefault("rol", "")).append("): ")
                              .append(p.getOrDefault("telefono", "")).append(", ")
                              .append(p.getOrDefault("email", "")).append("\n");
                        }
                    }
                    sb.append("\n");
                }
                salida = sb.toString();
            }

            if (output != null) {
                try (FileWriter fw = new FileWriter(output)) {
                    fw.write(salida);
                }
                System.out.println("Resultados guardados en: " + output);
            } else {
                System.out.print(salida);
            }
        } catch (IOException e) {
            System.err.println("Error al escribir salida: " + e.getMessage());
            System.exit(1);
        }
    }
}
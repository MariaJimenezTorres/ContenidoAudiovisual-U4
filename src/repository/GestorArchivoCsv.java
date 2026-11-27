package repository;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import model.Actor;
import model.ContenidoAudiovisual;
import model.Documental;
import model.Investigador;
import model.Pelicula;
import model.SerieDeTV;
import model.Temporada;

public class GestorArchivoCsv implements LectorContenido, GuardadorContenido {
    private static final String SEPARADOR_CAMPOS = ";";
    private static final String SEPARADOR_LISTA = "\\|";
    private static final String SEPARADOR_PAR = "-";

    @Override
    public List<ContenidoAudiovisual> leerContenidos(String rutaArchivo) throws IOException {
        validarRuta(rutaArchivo);
        Path path = Paths.get(rutaArchivo);
        if (!Files.exists(path)) {
            throw new IOException("No se encontró el archivo CSV en la ruta: " + rutaArchivo);
        }

        List<ContenidoAudiovisual> contenidos = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String linea;
            int numeroLinea = 0;
            while ((linea = reader.readLine()) != null) {
                numeroLinea++;
                String limpia = linea.trim();
                if (limpia.isEmpty() || esEncabezado(limpia)) {
                    continue;
                }
                contenidos.add(parsearLinea(limpia, numeroLinea));
            }
        }
        return contenidos;
    }

    @Override
    public void guardarContenidos(String rutaArchivo, List<ContenidoAudiovisual> contenidos) throws IOException {
        validarRuta(rutaArchivo);
        if (contenidos == null) {
            throw new IllegalArgumentException("La lista de contenidos no puede ser nula.");
        }

        Path path = Paths.get(rutaArchivo);
        Path carpetaPadre = path.getParent();
        if (carpetaPadre != null && !Files.exists(carpetaPadre)) {
            Files.createDirectories(carpetaPadre);
        }

        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            writer.write("TIPO;TITULO;DURACION_MIN;GENERO;DETALLE_1;DETALLE_2");
            writer.newLine();
            for (ContenidoAudiovisual contenido : contenidos) {
                writer.write(formatearContenido(contenido));
                writer.newLine();
            }
        }
    }

    private void validarRuta(String rutaArchivo) {
        if (rutaArchivo == null || rutaArchivo.trim().isEmpty()) {
            throw new IllegalArgumentException("La ruta del archivo no puede estar vacía.");
        }
    }

    private boolean esEncabezado(String linea) {
        return linea.toUpperCase().startsWith("TIPO;");
    }

    private ContenidoAudiovisual parsearLinea(String linea, int numeroLinea) {
        String[] partes = linea.split(SEPARADOR_CAMPOS, -1);
        if (partes.length < 6) {
            throw new IllegalArgumentException(
                    "Formato CSV inválido en la línea " + numeroLinea + ": se esperaban 6 campos."
            );
        }

        String tipo = partes[0].trim().toUpperCase();
        String titulo = partes[1].trim();
        int duracion = parsearEnteroPositivo(partes[2].trim(), "duración", numeroLinea);
        String genero = partes[3].trim();
        String detalle1 = partes[4].trim();
        String detalle2 = partes[5].trim();

        return switch (tipo) {
            case "PELICULA" -> crearPelicula(titulo, duracion, genero, detalle1, detalle2, numeroLinea);
            case "SERIE" -> crearSerie(titulo, duracion, genero, detalle1, numeroLinea);
            case "DOCUMENTAL" -> crearDocumental(titulo, duracion, genero, detalle1, detalle2, numeroLinea);
            default -> throw new IllegalArgumentException(
                    "Tipo de contenido no soportado en la línea " + numeroLinea + ": " + tipo
            );
        };
    }

    private int parsearEnteroPositivo(String texto, String campo, int numeroLinea) {
        try {
            int valor = Integer.parseInt(texto);
            if (valor <= 0) {
                throw new IllegalArgumentException(
                        "El campo " + campo + " debe ser mayor que cero en la línea " + numeroLinea
                );
            }
            return valor;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Número inválido en el campo " + campo + " en la línea " + numeroLinea + ": " + texto, e
            );
        }
    }

    private Pelicula crearPelicula(String titulo, int duracion, String genero,
                                  String estudio, String actoresTexto, int numeroLinea) {
        List<Actor> actores = parsearActores(actoresTexto, numeroLinea);
        return new Pelicula(titulo, duracion, genero, estudio, actores);
    }

    private List<Actor> parsearActores(String texto, int numeroLinea) {
        List<Actor> actores = new ArrayList<>();
        if (texto.isEmpty()) {
            return actores;
        }
        for (String item : texto.split(SEPARADOR_LISTA)) {
            String[] datos = item.split(SEPARADOR_PAR);
            if (datos.length < 2) {
                throw new IllegalArgumentException(
                        "Formato de actor inválido en la línea " + numeroLinea + ": " + item
                );
            }
            actores.add(new Actor(datos[0].trim(), datos[1].trim()));
        }
        return actores;
    }

    private SerieDeTV crearSerie(String titulo, int duracion, String genero,
                                 String temporadasTexto, int numeroLinea) {
        List<Temporada> temporadas = parsearTemporadas(temporadasTexto, numeroLinea);
        return new SerieDeTV(titulo, duracion, genero, temporadas);
    }

    private List<Temporada> parsearTemporadas(String texto, int numeroLinea) {
        List<Temporada> temporadas = new ArrayList<>();
        if (texto.isEmpty()) {
            return temporadas;
        }
        for (String item : texto.split(SEPARADOR_LISTA)) {
            String[] datos = item.split(SEPARADOR_PAR);
            if (datos.length < 2) {
                throw new IllegalArgumentException(
                        "Formato de temporada inválido en la línea " + numeroLinea + ": " + item
                );
            }
            int numTemp = parsearEnteroPositivo(datos[0].trim(), "número de temporada", numeroLinea);
            int episodios = parsearEnteroPositivo(datos[1].trim(), "cantidad de episodios", numeroLinea);
            temporadas.add(new Temporada(numTemp, episodios));
        }
        return temporadas;
    }

    private Documental crearDocumental(String titulo, int duracion, String genero,
                                       String tema, String investigadorTexto, int numeroLinea) {
        String[] datos = investigadorTexto.split(SEPARADOR_PAR);
        if (datos.length < 2) {
            throw new IllegalArgumentException(
                    "Formato de investigador inválido en la línea " + numeroLinea + ": " + investigadorTexto
            );
        }
        Investigador investigador = new Investigador(datos[0].trim(), datos[1].trim());
        return new Documental(titulo, duracion, genero, tema, investigador);
    }

    private String formatearContenido(ContenidoAudiovisual contenido) {
        String base = contenido.getTipoContenido() + SEPARADOR_CAMPOS
                + contenido.getTitulo() + SEPARADOR_CAMPOS
                + contenido.getDuracionMinutos() + SEPARADOR_CAMPOS
                + contenido.getGenero();

        if (contenido instanceof Pelicula pelicula) {
            return base + SEPARADOR_CAMPOS + pelicula.getEstudio()
                    + SEPARADOR_CAMPOS + formatearActores(pelicula.getActores());
        }
        if (contenido instanceof SerieDeTV serie) {
            return base + SEPARADOR_CAMPOS + formatearTemporadas(serie.getTemporadas())
                    + SEPARADOR_CAMPOS;
        }
        if (contenido instanceof Documental documental) {
            Investigador inv = documental.getInvestigador();
            return base + SEPARADOR_CAMPOS + documental.getTema()
                    + SEPARADOR_CAMPOS + inv.getNombre() + "-" + inv.getEspecialidad();
        }
        throw new IllegalArgumentException("Tipo de contenido no soportado: " + contenido.getClass().getName());
    }

    private String formatearActores(List<Actor> actores) {
        List<String> partes = new ArrayList<>();
        for (Actor actor : actores) {
            partes.add(actor.getNombre() + "-" + actor.getNacionalidad());
        }
        return String.join("|", partes);
    }

    private String formatearTemporadas(List<Temporada> temporadas) {
        List<String> partes = new ArrayList<>();
        for (Temporada temp : temporadas) {
            partes.add(temp.getNumeroTemporada() + "-" + temp.getCantidadEpisodios());
        }
        return String.join("|", partes);
    }
}
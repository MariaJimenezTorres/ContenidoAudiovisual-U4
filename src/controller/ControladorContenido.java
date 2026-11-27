package controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.Actor;
import model.ContenidoAudiovisual;
import model.Documental;
import model.Investigador;
import model.Pelicula;
import model.SerieDeTV;
import model.Temporada;
import repository.GuardadorContenido;
import repository.LectorContenido;

public class ControladorContenido {
    private final LectorContenido lector;
    private final GuardadorContenido guardador;
    private final List<ContenidoAudiovisual> contenidos;

    public ControladorContenido(LectorContenido lector, GuardadorContenido guardador) {
        if (lector == null || guardador == null) {
            throw new IllegalArgumentException("El lector y el guardador no pueden ser nulos.");
        }
        this.lector = lector;
        this.guardador = guardador;
        this.contenidos = new ArrayList<>();
    }

    public int cargarDesdeCsv(String rutaArchivo) throws IOException {
        List<ContenidoAudiovisual> cargados = lector.leerContenidos(rutaArchivo);
        contenidos.clear();
        contenidos.addAll(cargados);
        return contenidos.size();
    }

    public void guardarEnCsv(String rutaArchivo) throws IOException {
        guardador.guardarContenidos(rutaArchivo, contenidos);
    }

    public List<ContenidoAudiovisual> listarContenidos() {
        return Collections.unmodifiableList(contenidos);
    }

    public List<ContenidoAudiovisual> buscarPorTitulo(String titulo) {
        List<ContenidoAudiovisual> resultados = new ArrayList<>();
        if (titulo == null || titulo.trim().isEmpty()) {
            return resultados;
        }
        String criterio = titulo.trim().toLowerCase();
        for (ContenidoAudiovisual item : contenidos) {
            if (item.getTitulo().toLowerCase().contains(criterio)) {
                resultados.add(item);
            }
        }
        return resultados;
    }

    public Pelicula agregarPelicula(String titulo, int duracionMinutos, String genero,
                                   String estudio, List<Actor> actores) {
        Pelicula pelicula = new Pelicula(titulo, duracionMinutos, genero, estudio, actores);
        contenidos.add(pelicula);
        return pelicula;
    }

    public SerieDeTV agregarSerie(String titulo, int duracionMinutos, String genero,
                                  List<Temporada> temporadas) {
        SerieDeTV serie = new SerieDeTV(titulo, duracionMinutos, genero, temporadas);
        contenidos.add(serie);
        return serie;
    }

    public Documental agregarDocumental(String titulo, int duracionMinutos, String genero,
                                        String tema, Investigador investigador) {
        Documental documental = new Documental(titulo, duracionMinutos, genero, tema, investigador);
        contenidos.add(documental);
        return documental;
    }
}
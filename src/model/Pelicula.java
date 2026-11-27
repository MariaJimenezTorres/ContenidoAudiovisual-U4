package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Pelicula extends ContenidoAudiovisual {
    private final String estudio;
    private final List<Actor> actores;

    public Pelicula(String titulo, int duracionMinutos, String genero, String estudio, List<Actor> actores) {
        super(titulo, duracionMinutos, genero);
        if (estudio == null || estudio.trim().isEmpty()) {
            throw new IllegalArgumentException("El estudio de la película no puede estar vacío.");
        }
        this.estudio = estudio.trim();
        this.actores = new ArrayList<>();
        if (actores != null) {
            for (Actor actor : actores) {
                agregarActor(actor);
            }
        }
    }

    public void agregarActor(Actor actor) {
        if (actor == null) {
            throw new IllegalArgumentException("El actor no puede ser nulo.");
        }
        if (!actores.contains(actor)) {
            actores.add(actor);
        }
    }

    public String getEstudio() {
        return estudio;
    }

    public List<Actor> getActores() {
        return Collections.unmodifiableList(actores);
    }

    @Override
    public String getTipoContenido() {
        return "PELICULA";
    }

    @Override
    public String toString() {
        return resumenBase() + " | Estudio: " + estudio + " | Actores: " + actores;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Pelicula pelicula)) return false;
        return super.equals(o)
                && estudio.equalsIgnoreCase(pelicula.estudio)
                && Objects.equals(actores, pelicula.actores);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), estudio.toLowerCase(), actores);
    }
}
package model;

import java.util.Objects;

public class Documental extends ContenidoAudiovisual {
    private final String tema;
    private final Investigador investigador;

    public Documental(String titulo, int duracionMinutos, String genero, String tema, Investigador investigador) {
        super(titulo, duracionMinutos, genero);
        if (tema == null || tema.trim().isEmpty()) {
            throw new IllegalArgumentException("El tema del documental no puede estar vacío.");
        }
        if (investigador == null) {
            throw new IllegalArgumentException("El investigador del documental no puede ser nulo.");
        }
        this.tema = tema.trim();
        this.investigador = investigador;
    }

    public String getTema() {
        return tema;
    }

    public Investigador getInvestigador() {
        return investigador;
    }

    @Override
    public String getTipoContenido() {
        return "DOCUMENTAL";
    }

    @Override
    public String toString() {
        return resumenBase() + " | Tema: " + tema + " | Investigador: " + investigador;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Documental documental)) return false;
        return super.equals(o)
                && tema.equalsIgnoreCase(documental.tema)
                && Objects.equals(investigador, documental.investigador);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), tema.toLowerCase(), investigador);
    }
}
package model;

import java.util.Objects;

public abstract class ContenidoAudiovisual {
    private final String titulo;
    private final int duracionMinutos;
    private final String genero;

    protected ContenidoAudiovisual(String titulo, int duracionMinutos, String genero) {
        this.titulo = validarTexto(titulo, "El título no puede estar vacío.");
        if (duracionMinutos <= 0) {
            throw new IllegalArgumentException("La duración en minutos debe ser mayor que cero.");
        }
        this.duracionMinutos = duracionMinutos;
        this.genero = validarTexto(genero, "El género no puede estar vacío.");
    }

    private String validarTexto(String valor, String mensajeError) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(mensajeError);
        }
        return valor.trim();
    }

    public String getTitulo() {
        return titulo;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public String getGenero() {
        return genero;
    }

    public abstract String getTipoContenido();

    public String resumenBase() {
        return "[" + getTipoContenido() + "] " + titulo
                + " (" + duracionMinutos + " min) - Género: " + genero;
    }

    @Override
    public String toString() {
        return resumenBase();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ContenidoAudiovisual otro)) return false;
        return duracionMinutos == otro.duracionMinutos
                && titulo.equalsIgnoreCase(otro.titulo)
                && genero.equalsIgnoreCase(otro.genero)
                && getTipoContenido().equalsIgnoreCase(otro.getTipoContenido());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getTipoContenido().toLowerCase(), titulo.toLowerCase(), duracionMinutos, genero.toLowerCase());
    }
}

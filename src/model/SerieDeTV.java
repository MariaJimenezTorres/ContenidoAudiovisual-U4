package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class SerieDeTV extends ContenidoAudiovisual {
    private final List<Temporada> temporadas;

    public SerieDeTV(String titulo, int duracionMinutos, String genero, List<Temporada> temporadas) {
        super(titulo, duracionMinutos, genero);
        this.temporadas = new ArrayList<>();
        if (temporadas != null) {
            for (Temporada temporada : temporadas) {
                agregarTemporada(temporada);
            }
        }
    }

    public void agregarTemporada(Temporada temporada) {
        if (temporada == null) {
            throw new IllegalArgumentException("La temporada no puede ser nula.");
        }
        if (!temporadas.contains(temporada)) {
            temporadas.add(temporada);
        }
    }

    public List<Temporada> getTemporadas() {
        return Collections.unmodifiableList(temporadas);
    }

    public int getTotalEpisodios() {
        int total = 0;
        for (Temporada temporada : temporadas) {
            total += temporada.getCantidadEpisodios();
        }
        return total;
    }

    @Override
    public String getTipoContenido() {
        return "SERIE";
    }

    @Override
    public String toString() {
        return resumenBase() + " | Temporadas: " + temporadas.size()
                + " (" + getTotalEpisodios() + " episodios) | Detalle: " + temporadas;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SerieDeTV serie)) return false;
        return super.equals(o) && Objects.equals(temporadas, serie.temporadas);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), temporadas);
    }
}
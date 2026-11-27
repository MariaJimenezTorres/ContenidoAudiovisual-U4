package model;

import java.util.Objects;

public class Temporada {
    private final int numeroTemporada;
    private final int cantidadEpisodios;

    public Temporada(int numeroTemporada, int cantidadEpisodios) {
        if (numeroTemporada <= 0) {
            throw new IllegalArgumentException("El número de temporada debe ser mayor que cero.");
        }
        if (cantidadEpisodios <= 0) {
            throw new IllegalArgumentException("La cantidad de episodios debe ser mayor que cero.");
        }
        this.numeroTemporada = numeroTemporada;
        this.cantidadEpisodios = cantidadEpisodios;
    }

    public int getNumeroTemporada() {
        return numeroTemporada;
    }

    public int getCantidadEpisodios() {
        return cantidadEpisodios;
    }

    @Override
    public String toString() {
        return "Temporada " + numeroTemporada + " (" + cantidadEpisodios + " episodios)";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Temporada temporada)) return false;
        return numeroTemporada == temporada.numeroTemporada
                && cantidadEpisodios == temporada.cantidadEpisodios;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numeroTemporada, cantidadEpisodios);
    }
}
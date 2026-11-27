package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ModeloTest {

    @Test
    void debeCrearPeliculaConActoresCorrectamente() {
        Actor actor = new Actor("Ana Lopez", "Ecuatoriana");
        Pelicula pelicula = new Pelicula(
                "El Secreto",
                115,
                "Drama",
                "Estudio Andes",
                List.of(actor)
        );

        assertEquals("PELICULA", pelicula.getTipoContenido());
        assertEquals(115, pelicula.getDuracionMinutos());
        assertEquals(1, pelicula.getActores().size());
        assertTrue(pelicula.getActores().contains(actor));
    }

    @Test
    void debeCalcularTotalEpisodiosEnSerie() {
        Temporada t1 = new Temporada(1, 10);
        Temporada t2 = new Temporada(2, 12);
        SerieDeTV serie = new SerieDeTV("Horizontes", 45, "Ciencia Ficcion", List.of(t1, t2));

        assertEquals(22, serie.getTotalEpisodios());
        assertEquals(2, serie.getTemporadas().size());
    }

    @Test
    void debeCrearDocumentalConInvestigador() {
        Investigador inv = new Investigador("Carlos Vera", "Geologia");
        Documental doc = new Documental("Rocas Vivas", 60, "Ciencia", "Mineria", inv);

        assertEquals("Mineria", doc.getTema());
        assertEquals("Carlos Vera", doc.getInvestigador().getNombre());
    }

    @Test
    void debeLanzarExcepcionConDuracionInvalida() {
        assertThrows(IllegalArgumentException.class, () ->
                new Documental("Titulo", 0, "Historia", "Tema", new Investigador("Luis", "Historia"))
        );
    }

    @Test
    void debeLanzarExcepcionConTextoVacio() {
        assertThrows(IllegalArgumentException.class, () ->
                new Actor("   ", "Peruana")
        );
    }
}
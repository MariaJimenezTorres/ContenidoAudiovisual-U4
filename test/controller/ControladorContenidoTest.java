package controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import model.Actor;
import model.ContenidoAudiovisual;
import model.Investigador;
import model.Temporada;
import org.junit.jupiter.api.Test;
import repository.GestorArchivoCsv;

class ControladorContenidoTest {

    @Test
    void debeAgregarYBuscarContenidosPorTitulo() {
        GestorArchivoCsv gestor = new GestorArchivoCsv();
        ControladorContenido controlador = new ControladorContenido(gestor, gestor);

        controlador.agregarPelicula(
                "Amanecer en los Andes",
                105,
                "Drama",
                "Estudio Sur",
                List.of(new Actor("Elena Paz", "Ecuatoriana"))
        );
        controlador.agregarSerie(
                "Codigos del Futuro",
                50,
                "Tecnologia",
                List.of(new Temporada(1, 6))
        );
        controlador.agregarDocumental(
                "Bosques Nublados",
                55,
                "Naturaleza",
                "Biodiversidad",
                new Investigador("Mateo Silva", "Ecologia")
        );

        assertEquals(3, controlador.listarContenidos().size());
        List<ContenidoAudiovisual> encontrados = controlador.buscarPorTitulo("andes");
        assertEquals(1, encontrados.size());
        assertEquals("Amanecer en los Andes", encontrados.get(0).getTitulo());
    }

    @Test
    void debeRetornarListaVaciaCuandoNoHayCoincidencias() {
        GestorArchivoCsv gestor = new GestorArchivoCsv();
        ControladorContenido controlador = new ControladorContenido(gestor, gestor);

        assertTrue(controlador.buscarPorTitulo("inexistente").isEmpty());
        assertTrue(controlador.buscarPorTitulo("   ").isEmpty());
    }
}
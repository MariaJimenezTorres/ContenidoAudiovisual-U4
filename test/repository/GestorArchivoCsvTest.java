package repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import model.Actor;
import model.ContenidoAudiovisual;
import model.Pelicula;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class GestorArchivoCsvTest {

    @TempDir
    Path carpetaTemporal;

    @Test
    void debeGuardarYLeerContenidosEnCsv() throws IOException {
        Path archivoCsv = carpetaTemporal.resolve("prueba.csv");
        GestorArchivoCsv gestor = new GestorArchivoCsv();

        Pelicula pelicula = new Pelicula(
                "Viaje",
                120,
                "Aventura",
                "Sol Films",
                List.of(new Actor("Sofia Ruiz", "Colombiana"))
        );
        List<ContenidoAudiovisual> originales = List.of(pelicula);

        gestor.guardarContenidos(archivoCsv.toString(), originales);
        List<ContenidoAudiovisual> leidos = gestor.leerContenidos(archivoCsv.toString());

        assertEquals(1, leidos.size());
        assertTrue(leidos.get(0) instanceof Pelicula);
        assertEquals("Viaje", leidos.get(0).getTitulo());
    }

    @Test
    void debeLeerListaVaciaSiSoloHayEncabezado() throws IOException {
        Path archivoCsv = carpetaTemporal.resolve("vacio.csv");
        Files.writeString(archivoCsv, "TIPO;TITULO;DURACION_MIN;GENERO;DETALLE_1;DETALLE_2\n");

        GestorArchivoCsv gestor = new GestorArchivoCsv();
        List<ContenidoAudiovisual> leidos = gestor.leerContenidos(archivoCsv.toString());

        assertTrue(leidos.isEmpty());
    }

    @Test
    void debeLanzarExcepcionSiArchivoNoExiste() {
        GestorArchivoCsv gestor = new GestorArchivoCsv();
        String rutaInexistente = carpetaTemporal.resolve("no_existe.csv").toString();

        assertThrows(IOException.class, () -> gestor.leerContenidos(rutaInexistente));
    }

    @Test
    void debeLanzarExcepcionConLineaCsvInvalida() throws IOException {
        Path archivoCsv = carpetaTemporal.resolve("malo.csv");
        Files.writeString(archivoCsv, "PELICULA;SoloPocosCampos\n");

        GestorArchivoCsv gestor = new GestorArchivoCsv();
        assertThrows(IllegalArgumentException.class, () -> gestor.leerContenidos(archivoCsv.toString()));
    }
}
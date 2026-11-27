package repository;

import java.io.IOException;
import java.util.List;
import model.ContenidoAudiovisual;

public interface LectorContenido {
    List<ContenidoAudiovisual> leerContenidos(String rutaArchivo) throws IOException;
}
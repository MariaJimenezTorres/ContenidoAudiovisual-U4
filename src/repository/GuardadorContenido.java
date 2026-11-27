package repository;

import java.io.IOException;
import java.util.List;
import model.ContenidoAudiovisual;

public interface GuardadorContenido {
    void guardarContenidos(String rutaArchivo, List<ContenidoAudiovisual> contenidos) throws IOException;
}
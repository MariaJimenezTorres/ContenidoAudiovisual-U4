package view;

import controller.ControladorContenido;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import model.Actor;
import model.ContenidoAudiovisual;
import model.Investigador;
import model.Temporada;

public class ConsolaVista {
    private static final String RUTA_POR_DEFECTO = "data/contenidos.csv";
    private final ControladorContenido controlador;
    private final Scanner scanner;

    public ConsolaVista(ControladorContenido controlador) {
        if (controlador == null) {
            throw new IllegalArgumentException("El controlador no puede ser nulo.");
        }
        this.controlador = controlador;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        cargarInicial();
        boolean continuar = true;
        while (continuar) {
            mostrarMenu();
            String opcion = scanner.nextLine().trim();
            continuar = procesarOpcion(opcion);
        }
    }

    private void cargarInicial() {
        try {
            int total = controlador.cargarDesdeCsv(RUTA_POR_DEFECTO);
            System.out.println("Se cargaron " + total + " contenidos desde " + RUTA_POR_DEFECTO);
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Aviso al cargar CSV inicial: " + e.getMessage());
        }
    }

    private void mostrarMenu() {
        System.out.println("\n=== SISTEMA DE CONTENIDO AUDIOVISUAL ===");
        System.out.println("1. Listar contenidos");
        System.out.println("2. Buscar contenido por título");
        System.out.println("3. Agregar película");
        System.out.println("4. Agregar serie de TV");
        System.out.println("5. Agregar documental");
        System.out.println("6. Guardar cambios en CSV");
        System.out.println("7. Recargar desde CSV");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    private boolean procesarOpcion(String opcion) {
        try {
            switch (opcion) {
                case "1" -> mostrarLista(controlador.listarContenidos());
                case "2" -> buscarContenido();
                case "3" -> registrarPelicula();
                case "4" -> registrarSerie();
                case "5" -> registrarDocumental();
                case "6" -> guardarCsv();
                case "7" -> recargarCsv();
                case "0" -> {
                    System.out.println("Saliendo del sistema...");
                    return false;
                }
                default -> System.out.println("Opción no válida. Intenta de nuevo.");
            }
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return true;
    }

    private void mostrarLista(List<ContenidoAudiovisual> lista) {
        if (lista.isEmpty()) {
            System.out.println("No hay contenidos registrados.");
            return;
        }
        for (int i = 0; i < lista.size(); i++) {
            System.out.println((i + 1) + ". " + lista.get(i));
        }
    }

    private void buscarContenido() {
        System.out.print("Título a buscar: ");
        String titulo = scanner.nextLine();
        List<ContenidoAudiovisual> encontrados = controlador.buscarPorTitulo(titulo);
        mostrarLista(encontrados);
    }

    private void registrarPelicula() {
        String titulo = pedirTexto("Título de la película: ");
        int duracion = pedirEnteroPositivo("Duración en minutos: ");
        String genero = pedirTexto("Género: ");
        String estudio = pedirTexto("Estudio: ");
        List<Actor> actores = pedirActores();

        controlador.agregarPelicula(titulo, duracion, genero, estudio, actores);
        System.out.println("Película agregada correctamente.");
    }

    private void registrarSerie() {
        String titulo = pedirTexto("Título de la serie: ");
        int duracion = pedirEnteroPositivo("Duración promedio del episodio (min): ");
        String genero = pedirTexto("Género: ");
        List<Temporada> temporadas = pedirTemporadas();

        controlador.agregarSerie(titulo, duracion, genero, temporadas);
        System.out.println("Serie agregada correctamente.");
    }

    private void registrarDocumental() {
        String titulo = pedirTexto("Título del documental: ");
        int duracion = pedirEnteroPositivo("Duración en minutos: ");
        String genero = pedirTexto("Género: ");
        String tema = pedirTexto("Tema: ");
        String nombreInv = pedirTexto("Nombre del investigador: ");
        String especialidadInv = pedirTexto("Especialidad del investigador: ");

        Investigador investigador = new Investigador(nombreInv, especialidadInv);
        controlador.agregarDocumental(titulo, duracion, genero, tema, investigador);
        System.out.println("Documental agregado correctamente.");
    }

    private List<Actor> pedirActores() {
        List<Actor> actores = new ArrayList<>();
        int cantidad = pedirEnteroNoNegativo("¿Cuántos actores deseas agregar? ");
        for (int i = 0; i < cantidad; i++) {
            String nombre = pedirTexto("Nombre del actor " + (i + 1) + ": ");
            String nacionalidad = pedirTexto("Nacionalidad del actor " + (i + 1) + ": ");
            actores.add(new Actor(nombre, nacionalidad));
        }
        return actores;
    }

    private List<Temporada> pedirTemporadas() {
        List<Temporada> temporadas = new ArrayList<>();
        int cantidad = pedirEnteroNoNegativo("¿Cuántas temporadas deseas agregar? ");
        for (int i = 0; i < cantidad; i++) {
            int numTemp = pedirEnteroPositivo("Número de temporada #" + (i + 1) + ": ");
            int episodios = pedirEnteroPositivo("Cantidad de episodios de la temporada " + numTemp + ": ");
            temporadas.add(new Temporada(numTemp, episodios));
        }
        return temporadas;
    }

    private void guardarCsv() throws IOException {
        controlador.guardarEnCsv(RUTA_POR_DEFECTO);
        System.out.println("Datos guardados en " + RUTA_POR_DEFECTO);
    }

    private void recargarCsv() throws IOException {
        int total = controlador.cargarDesdeCsv(RUTA_POR_DEFECTO);
        System.out.println("Se recargaron " + total + " contenidos desde " + RUTA_POR_DEFECTO);
    }

    private String pedirTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    private int pedirEnteroPositivo(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            try {
                int valor = Integer.parseInt(entrada);
                if (valor > 0) {
                    return valor;
                }
                System.out.println("Ingresa un número mayor que cero.");
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Escribe un número entero.");
            }
        }
    }

    private int pedirEnteroNoNegativo(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            try {
                int valor = Integer.parseInt(entrada);
                if (valor >= 0) {
                    return valor;
                }
                System.out.println("Ingresa un número igual o mayor que cero.");
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Escribe un número entero.");
            }
        }
    }
}
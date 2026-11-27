package view;

import controller.ControladorContenido;
import repository.GestorArchivoCsv;

public class Main {
    public static void main(String[] args) {
        GestorArchivoCsv gestorCsv = new GestorArchivoCsv();
        ControladorContenido controlador = new ControladorContenido(gestorCsv, gestorCsv);
        ConsolaVista vista = new ConsolaVista(controlador);
        vista.iniciar();
    }
}
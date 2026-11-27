package model;

import java.util.Objects;

public class Investigador {
    private final String nombre;
    private final String especialidad;

    public Investigador(String nombre, String especialidad) {
        this.nombre = validarTextoNoVacio(nombre, "El nombre del investigador no puede estar vacío.");
        this.especialidad = validarTextoNoVacio(especialidad, "La especialidad no puede estar vacía.");
    }

    private String validarTextoNoVacio(String valor, String mensajeError) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(mensajeError);
        }
        return valor.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    @Override
    public String toString() {
        return nombre + " - " + especialidad;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Investigador that)) return false;
        return nombre.equalsIgnoreCase(that.nombre)
                && especialidad.equalsIgnoreCase(that.especialidad);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre.toLowerCase(), especialidad.toLowerCase());
    }
}
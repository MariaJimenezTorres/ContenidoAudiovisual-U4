package model;

import java.util.Objects;

public class Actor {
    private final String nombre;
    private final String nacionalidad;

    public Actor(String nombre, String nacionalidad) {
        this.nombre = validarTextoNoVacio(nombre, "El nombre del actor no puede estar vacío.");
        this.nacionalidad = validarTextoNoVacio(nacionalidad, "La nacionalidad no puede estar vacía.");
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

    public String getNacionalidad() {
        return nacionalidad;
    }

    @Override
    public String toString() {
        return nombre + " (" + nacionalidad + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Actor actor)) return false;
        return nombre.equalsIgnoreCase(actor.nombre)
                && nacionalidad.equalsIgnoreCase(actor.nacionalidad);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre.toLowerCase(), nacionalidad.toLowerCase());
    }
}
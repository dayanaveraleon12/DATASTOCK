package com.mycompany.datastock.domain.enumeration;

/**
 * The EstadoRegistro enumeration.
 */
public enum EstadoRegistro {
    ACTIVO("Activo"),
    INACTIVO("Inactivo");

    private final String value;

    EstadoRegistro(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}

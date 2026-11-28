package com.mycompany.datastock.domain.enumeration;

/**
 * The EstadoOperacion enumeration.
 */
public enum EstadoOperacion {
    PENDIENTE("Pendiente"),
    ACEPTADA("Aceptada"),
    RECHAZADA("Rechazada");

    private final String value;

    EstadoOperacion(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}

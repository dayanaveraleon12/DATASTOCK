package com.mycompany.datastock.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.datastock.domain.ProductoSitioSalida} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProductoSitioSalidaDTO implements Serializable {

    private Long id;

    @NotNull
    private ProductoSitioDTO productoSitio;

    @NotNull
    private SalidaDTO salida;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ProductoSitioDTO getProductoSitio() {
        return productoSitio;
    }

    public void setProductoSitio(ProductoSitioDTO productoSitio) {
        this.productoSitio = productoSitio;
    }

    public SalidaDTO getSalida() {
        return salida;
    }

    public void setSalida(SalidaDTO salida) {
        this.salida = salida;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProductoSitioSalidaDTO)) {
            return false;
        }

        ProductoSitioSalidaDTO productoSitioSalidaDTO = (ProductoSitioSalidaDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, productoSitioSalidaDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProductoSitioSalidaDTO{" +
            "id=" + getId() +
            ", productoSitio=" + getProductoSitio() +
            ", salida=" + getSalida() +
            "}";
    }
}

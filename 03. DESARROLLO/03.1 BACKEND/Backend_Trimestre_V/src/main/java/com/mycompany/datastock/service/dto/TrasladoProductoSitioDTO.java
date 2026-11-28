package com.mycompany.datastock.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.datastock.domain.TrasladoProductoSitio} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TrasladoProductoSitioDTO implements Serializable {

    private Long id;

    @NotNull
    private TrasladoDTO traslado;

    @NotNull
    private ProductoSitioDTO productoSitio;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TrasladoDTO getTraslado() {
        return traslado;
    }

    public void setTraslado(TrasladoDTO traslado) {
        this.traslado = traslado;
    }

    public ProductoSitioDTO getProductoSitio() {
        return productoSitio;
    }

    public void setProductoSitio(ProductoSitioDTO productoSitio) {
        this.productoSitio = productoSitio;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TrasladoProductoSitioDTO)) {
            return false;
        }

        TrasladoProductoSitioDTO trasladoProductoSitioDTO = (TrasladoProductoSitioDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, trasladoProductoSitioDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TrasladoProductoSitioDTO{" +
            "id=" + getId() +
            ", traslado=" + getTraslado() +
            ", productoSitio=" + getProductoSitio() +
            "}";
    }
}

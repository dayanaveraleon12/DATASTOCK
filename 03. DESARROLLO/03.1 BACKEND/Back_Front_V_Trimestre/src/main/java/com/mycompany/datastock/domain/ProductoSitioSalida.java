package com.mycompany.datastock.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;

/**
 * A ProductoSitioSalida.
 */
@Entity
@Table(name = "producto_sitio_salida")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProductoSitioSalida implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(
        value = { "producto", "sitio", "lote", "estadoProducto", "remisioneses", "trasladosProductoSitios", "productosSitioSalidas" },
        allowSetters = true
    )
    private ProductoSitio productoSitio;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "cuentaSitio", "motivoSalida", "productosSitioSalidas" }, allowSetters = true)
    private Salida salida;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ProductoSitioSalida id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ProductoSitio getProductoSitio() {
        return this.productoSitio;
    }

    public void setProductoSitio(ProductoSitio productoSitio) {
        this.productoSitio = productoSitio;
    }

    public ProductoSitioSalida productoSitio(ProductoSitio productoSitio) {
        this.setProductoSitio(productoSitio);
        return this;
    }

    public Salida getSalida() {
        return this.salida;
    }

    public void setSalida(Salida salida) {
        this.salida = salida;
    }

    public ProductoSitioSalida salida(Salida salida) {
        this.setSalida(salida);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProductoSitioSalida)) {
            return false;
        }
        return getId() != null && getId().equals(((ProductoSitioSalida) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProductoSitioSalida{" +
            "id=" + getId() +
            "}";
    }
}

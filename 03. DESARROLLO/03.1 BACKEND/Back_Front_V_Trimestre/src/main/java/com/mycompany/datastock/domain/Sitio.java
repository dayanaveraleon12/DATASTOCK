package com.mycompany.datastock.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * A Sitio.
 */
@Entity
@Table(name = "sitio")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Sitio implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 200)
    @Column(name = "nombre", length = 200, nullable = false, unique = true)
    private String nombre;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "sitio")
    @JsonIgnoreProperties(
        value = { "producto", "sitio", "lote", "estadoProducto", "remisioneses", "trasladosProductoSitios", "productosSitioSalidas" },
        allowSetters = true
    )
    private Set<ProductoSitio> productosSitios = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "sitio")
    @JsonIgnoreProperties(value = { "cuenta", "sitio", "codigoses", "trasladoses", "salidases" }, allowSetters = true)
    private Set<CuentaSitio> cuentasSitios = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "sitioDestino")
    @JsonIgnoreProperties(value = { "productoSitio", "codigo", "sitioDestino" }, allowSetters = true)
    private Set<Remision> remisionesDestinos = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "sitioDestino")
    @JsonIgnoreProperties(value = { "cuentaSitio", "sitioDestino", "codigo", "trasladosProductoSitios" }, allowSetters = true)
    private Set<Traslado> trasladosDestinos = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Sitio id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public Sitio nombre(String nombre) {
        this.setNombre(nombre);
        return this;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Set<ProductoSitio> getProductosSitios() {
        return this.productosSitios;
    }

    public void setProductosSitios(Set<ProductoSitio> productoSitios) {
        if (this.productosSitios != null) {
            this.productosSitios.forEach(i -> i.setSitio(null));
        }
        if (productoSitios != null) {
            productoSitios.forEach(i -> i.setSitio(this));
        }
        this.productosSitios = productoSitios;
    }

    public Sitio productosSitios(Set<ProductoSitio> productoSitios) {
        this.setProductosSitios(productoSitios);
        return this;
    }

    public Sitio addProductosSitio(ProductoSitio productoSitio) {
        this.productosSitios.add(productoSitio);
        productoSitio.setSitio(this);
        return this;
    }

    public Sitio removeProductosSitio(ProductoSitio productoSitio) {
        this.productosSitios.remove(productoSitio);
        productoSitio.setSitio(null);
        return this;
    }

    public Set<CuentaSitio> getCuentasSitios() {
        return this.cuentasSitios;
    }

    public void setCuentasSitios(Set<CuentaSitio> cuentaSitios) {
        if (this.cuentasSitios != null) {
            this.cuentasSitios.forEach(i -> i.setSitio(null));
        }
        if (cuentaSitios != null) {
            cuentaSitios.forEach(i -> i.setSitio(this));
        }
        this.cuentasSitios = cuentaSitios;
    }

    public Sitio cuentasSitios(Set<CuentaSitio> cuentaSitios) {
        this.setCuentasSitios(cuentaSitios);
        return this;
    }

    public Sitio addCuentasSitio(CuentaSitio cuentaSitio) {
        this.cuentasSitios.add(cuentaSitio);
        cuentaSitio.setSitio(this);
        return this;
    }

    public Sitio removeCuentasSitio(CuentaSitio cuentaSitio) {
        this.cuentasSitios.remove(cuentaSitio);
        cuentaSitio.setSitio(null);
        return this;
    }

    public Set<Remision> getRemisionesDestinos() {
        return this.remisionesDestinos;
    }

    public void setRemisionesDestinos(Set<Remision> remisions) {
        if (this.remisionesDestinos != null) {
            this.remisionesDestinos.forEach(i -> i.setSitioDestino(null));
        }
        if (remisions != null) {
            remisions.forEach(i -> i.setSitioDestino(this));
        }
        this.remisionesDestinos = remisions;
    }

    public Sitio remisionesDestinos(Set<Remision> remisions) {
        this.setRemisionesDestinos(remisions);
        return this;
    }

    public Sitio addRemisionesDestino(Remision remision) {
        this.remisionesDestinos.add(remision);
        remision.setSitioDestino(this);
        return this;
    }

    public Sitio removeRemisionesDestino(Remision remision) {
        this.remisionesDestinos.remove(remision);
        remision.setSitioDestino(null);
        return this;
    }

    public Set<Traslado> getTrasladosDestinos() {
        return this.trasladosDestinos;
    }

    public void setTrasladosDestinos(Set<Traslado> traslados) {
        if (this.trasladosDestinos != null) {
            this.trasladosDestinos.forEach(i -> i.setSitioDestino(null));
        }
        if (traslados != null) {
            traslados.forEach(i -> i.setSitioDestino(this));
        }
        this.trasladosDestinos = traslados;
    }

    public Sitio trasladosDestinos(Set<Traslado> traslados) {
        this.setTrasladosDestinos(traslados);
        return this;
    }

    public Sitio addTrasladosDestino(Traslado traslado) {
        this.trasladosDestinos.add(traslado);
        traslado.setSitioDestino(this);
        return this;
    }

    public Sitio removeTrasladosDestino(Traslado traslado) {
        this.trasladosDestinos.remove(traslado);
        traslado.setSitioDestino(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Sitio)) {
            return false;
        }
        return getId() != null && getId().equals(((Sitio) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Sitio{" +
            "id=" + getId() +
            ", nombre='" + getNombre() + "'" +
            "}";
    }
}

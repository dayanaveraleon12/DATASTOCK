package com.mycompany.datastock.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * A ProductoSitio.
 */
@Entity
@Table(name = "producto_sitio")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProductoSitio implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "cantidad_sitio", nullable = false)
    private Integer cantidadSitio;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "categoria", "presentacion", "marca", "loteses", "productosSitios" }, allowSetters = true)
    private Producto producto;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "productosSitios", "cuentasSitios", "remisionesDestinos", "trasladosDestinos" }, allowSetters = true)
    private Sitio sitio;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "producto", "productosSitios" }, allowSetters = true)
    private Lote lote;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "productosSitios" }, allowSetters = true)
    private EstadoProducto estadoProducto;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "productoSitio")
    @JsonIgnoreProperties(value = { "productoSitio", "codigo", "sitioDestino" }, allowSetters = true)
    private Set<Remision> remisioneses = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "productoSitio")
    @JsonIgnoreProperties(value = { "traslado", "productoSitio" }, allowSetters = true)
    private Set<TrasladoProductoSitio> trasladosProductoSitios = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "productoSitio")
    @JsonIgnoreProperties(value = { "productoSitio", "salida" }, allowSetters = true)
    private Set<ProductoSitioSalida> productosSitioSalidas = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ProductoSitio id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getCantidadSitio() {
        return this.cantidadSitio;
    }

    public ProductoSitio cantidadSitio(Integer cantidadSitio) {
        this.setCantidadSitio(cantidadSitio);
        return this;
    }

    public void setCantidadSitio(Integer cantidadSitio) {
        this.cantidadSitio = cantidadSitio;
    }

    public Producto getProducto() {
        return this.producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public ProductoSitio producto(Producto producto) {
        this.setProducto(producto);
        return this;
    }

    public Sitio getSitio() {
        return this.sitio;
    }

    public void setSitio(Sitio sitio) {
        this.sitio = sitio;
    }

    public ProductoSitio sitio(Sitio sitio) {
        this.setSitio(sitio);
        return this;
    }

    public Lote getLote() {
        return this.lote;
    }

    public void setLote(Lote lote) {
        this.lote = lote;
    }

    public ProductoSitio lote(Lote lote) {
        this.setLote(lote);
        return this;
    }

    public EstadoProducto getEstadoProducto() {
        return this.estadoProducto;
    }

    public void setEstadoProducto(EstadoProducto estadoProducto) {
        this.estadoProducto = estadoProducto;
    }

    public ProductoSitio estadoProducto(EstadoProducto estadoProducto) {
        this.setEstadoProducto(estadoProducto);
        return this;
    }

    public Set<Remision> getRemisioneses() {
        return this.remisioneses;
    }

    public void setRemisioneses(Set<Remision> remisions) {
        if (this.remisioneses != null) {
            this.remisioneses.forEach(i -> i.setProductoSitio(null));
        }
        if (remisions != null) {
            remisions.forEach(i -> i.setProductoSitio(this));
        }
        this.remisioneses = remisions;
    }

    public ProductoSitio remisioneses(Set<Remision> remisions) {
        this.setRemisioneses(remisions);
        return this;
    }

    public ProductoSitio addRemisiones(Remision remision) {
        this.remisioneses.add(remision);
        remision.setProductoSitio(this);
        return this;
    }

    public ProductoSitio removeRemisiones(Remision remision) {
        this.remisioneses.remove(remision);
        remision.setProductoSitio(null);
        return this;
    }

    public Set<TrasladoProductoSitio> getTrasladosProductoSitios() {
        return this.trasladosProductoSitios;
    }

    public void setTrasladosProductoSitios(Set<TrasladoProductoSitio> trasladoProductoSitios) {
        if (this.trasladosProductoSitios != null) {
            this.trasladosProductoSitios.forEach(i -> i.setProductoSitio(null));
        }
        if (trasladoProductoSitios != null) {
            trasladoProductoSitios.forEach(i -> i.setProductoSitio(this));
        }
        this.trasladosProductoSitios = trasladoProductoSitios;
    }

    public ProductoSitio trasladosProductoSitios(Set<TrasladoProductoSitio> trasladoProductoSitios) {
        this.setTrasladosProductoSitios(trasladoProductoSitios);
        return this;
    }

    public ProductoSitio addTrasladosProductoSitio(TrasladoProductoSitio trasladoProductoSitio) {
        this.trasladosProductoSitios.add(trasladoProductoSitio);
        trasladoProductoSitio.setProductoSitio(this);
        return this;
    }

    public ProductoSitio removeTrasladosProductoSitio(TrasladoProductoSitio trasladoProductoSitio) {
        this.trasladosProductoSitios.remove(trasladoProductoSitio);
        trasladoProductoSitio.setProductoSitio(null);
        return this;
    }

    public Set<ProductoSitioSalida> getProductosSitioSalidas() {
        return this.productosSitioSalidas;
    }

    public void setProductosSitioSalidas(Set<ProductoSitioSalida> productoSitioSalidas) {
        if (this.productosSitioSalidas != null) {
            this.productosSitioSalidas.forEach(i -> i.setProductoSitio(null));
        }
        if (productoSitioSalidas != null) {
            productoSitioSalidas.forEach(i -> i.setProductoSitio(this));
        }
        this.productosSitioSalidas = productoSitioSalidas;
    }

    public ProductoSitio productosSitioSalidas(Set<ProductoSitioSalida> productoSitioSalidas) {
        this.setProductosSitioSalidas(productoSitioSalidas);
        return this;
    }

    public ProductoSitio addProductosSitioSalida(ProductoSitioSalida productoSitioSalida) {
        this.productosSitioSalidas.add(productoSitioSalida);
        productoSitioSalida.setProductoSitio(this);
        return this;
    }

    public ProductoSitio removeProductosSitioSalida(ProductoSitioSalida productoSitioSalida) {
        this.productosSitioSalidas.remove(productoSitioSalida);
        productoSitioSalida.setProductoSitio(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProductoSitio)) {
            return false;
        }
        return getId() != null && getId().equals(((ProductoSitio) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProductoSitio{" +
            "id=" + getId() +
            ", cantidadSitio=" + getCantidadSitio() +
            "}";
    }
}

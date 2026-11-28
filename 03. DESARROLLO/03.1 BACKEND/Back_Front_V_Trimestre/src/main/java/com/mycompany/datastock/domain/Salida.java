package com.mycompany.datastock.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 * A Salida.
 */
@Entity
@Table(name = "salida")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Salida implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "fecha_carga", nullable = false)
    private LocalDate fechaCarga;

    @NotNull
    @Size(max = 255)
    @Column(name = "nombre_excel", length = 255, nullable = false)
    private String nombreExcel;

    @NotNull
    @Size(max = 255)
    @Column(name = "archivo_excel", length = 255, nullable = false)
    private String archivoExcel;

    @NotNull
    @Column(name = "cantidad_a_sacar", nullable = false)
    private Integer cantidadASacar;

    @Size(max = 255)
    @Column(name = "respaldo_imagen", length = 255)
    private String respaldoImagen;

    @Size(max = 150)
    @Column(name = "observaciones", length = 150)
    private String observaciones;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "cuenta", "sitio", "codigoses", "trasladoses", "salidases" }, allowSetters = true)
    private CuentaSitio cuentaSitio;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "salidases" }, allowSetters = true)
    private MotivoSalida motivoSalida;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "salida")
    @JsonIgnoreProperties(value = { "productoSitio", "salida" }, allowSetters = true)
    private Set<ProductoSitioSalida> productosSitioSalidas = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Salida id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getFechaCarga() {
        return this.fechaCarga;
    }

    public Salida fechaCarga(LocalDate fechaCarga) {
        this.setFechaCarga(fechaCarga);
        return this;
    }

    public void setFechaCarga(LocalDate fechaCarga) {
        this.fechaCarga = fechaCarga;
    }

    public String getNombreExcel() {
        return this.nombreExcel;
    }

    public Salida nombreExcel(String nombreExcel) {
        this.setNombreExcel(nombreExcel);
        return this;
    }

    public void setNombreExcel(String nombreExcel) {
        this.nombreExcel = nombreExcel;
    }

    public String getArchivoExcel() {
        return this.archivoExcel;
    }

    public Salida archivoExcel(String archivoExcel) {
        this.setArchivoExcel(archivoExcel);
        return this;
    }

    public void setArchivoExcel(String archivoExcel) {
        this.archivoExcel = archivoExcel;
    }

    public Integer getCantidadASacar() {
        return this.cantidadASacar;
    }

    public Salida cantidadASacar(Integer cantidadASacar) {
        this.setCantidadASacar(cantidadASacar);
        return this;
    }

    public void setCantidadASacar(Integer cantidadASacar) {
        this.cantidadASacar = cantidadASacar;
    }

    public String getRespaldoImagen() {
        return this.respaldoImagen;
    }

    public Salida respaldoImagen(String respaldoImagen) {
        this.setRespaldoImagen(respaldoImagen);
        return this;
    }

    public void setRespaldoImagen(String respaldoImagen) {
        this.respaldoImagen = respaldoImagen;
    }

    public String getObservaciones() {
        return this.observaciones;
    }

    public Salida observaciones(String observaciones) {
        this.setObservaciones(observaciones);
        return this;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public CuentaSitio getCuentaSitio() {
        return this.cuentaSitio;
    }

    public void setCuentaSitio(CuentaSitio cuentaSitio) {
        this.cuentaSitio = cuentaSitio;
    }

    public Salida cuentaSitio(CuentaSitio cuentaSitio) {
        this.setCuentaSitio(cuentaSitio);
        return this;
    }

    public MotivoSalida getMotivoSalida() {
        return this.motivoSalida;
    }

    public void setMotivoSalida(MotivoSalida motivoSalida) {
        this.motivoSalida = motivoSalida;
    }

    public Salida motivoSalida(MotivoSalida motivoSalida) {
        this.setMotivoSalida(motivoSalida);
        return this;
    }

    public Set<ProductoSitioSalida> getProductosSitioSalidas() {
        return this.productosSitioSalidas;
    }

    public void setProductosSitioSalidas(Set<ProductoSitioSalida> productoSitioSalidas) {
        if (this.productosSitioSalidas != null) {
            this.productosSitioSalidas.forEach(i -> i.setSalida(null));
        }
        if (productoSitioSalidas != null) {
            productoSitioSalidas.forEach(i -> i.setSalida(this));
        }
        this.productosSitioSalidas = productoSitioSalidas;
    }

    public Salida productosSitioSalidas(Set<ProductoSitioSalida> productoSitioSalidas) {
        this.setProductosSitioSalidas(productoSitioSalidas);
        return this;
    }

    public Salida addProductosSitioSalida(ProductoSitioSalida productoSitioSalida) {
        this.productosSitioSalidas.add(productoSitioSalida);
        productoSitioSalida.setSalida(this);
        return this;
    }

    public Salida removeProductosSitioSalida(ProductoSitioSalida productoSitioSalida) {
        this.productosSitioSalidas.remove(productoSitioSalida);
        productoSitioSalida.setSalida(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Salida)) {
            return false;
        }
        return getId() != null && getId().equals(((Salida) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Salida{" +
            "id=" + getId() +
            ", fechaCarga='" + getFechaCarga() + "'" +
            ", nombreExcel='" + getNombreExcel() + "'" +
            ", archivoExcel='" + getArchivoExcel() + "'" +
            ", cantidadASacar=" + getCantidadASacar() +
            ", respaldoImagen='" + getRespaldoImagen() + "'" +
            ", observaciones='" + getObservaciones() + "'" +
            "}";
    }
}

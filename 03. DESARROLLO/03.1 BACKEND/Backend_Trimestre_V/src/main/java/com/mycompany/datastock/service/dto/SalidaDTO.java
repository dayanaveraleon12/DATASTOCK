package com.mycompany.datastock.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.datastock.domain.Salida} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SalidaDTO implements Serializable {

    private Long id;

    @NotNull
    private LocalDate fechaCarga;

    @NotNull
    @Size(max = 255)
    private String nombreExcel;

    @NotNull
    @Size(max = 255)
    private String archivoExcel;

    @NotNull
    private Integer cantidadASacar;

    @Size(max = 255)
    private String respaldoImagen;

    @Size(max = 150)
    private String observaciones;

    @NotNull
    private CuentaSitioDTO cuentaSitio;

    @NotNull
    private MotivoSalidaDTO motivoSalida;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getFechaCarga() {
        return fechaCarga;
    }

    public void setFechaCarga(LocalDate fechaCarga) {
        this.fechaCarga = fechaCarga;
    }

    public String getNombreExcel() {
        return nombreExcel;
    }

    public void setNombreExcel(String nombreExcel) {
        this.nombreExcel = nombreExcel;
    }

    public String getArchivoExcel() {
        return archivoExcel;
    }

    public void setArchivoExcel(String archivoExcel) {
        this.archivoExcel = archivoExcel;
    }

    public Integer getCantidadASacar() {
        return cantidadASacar;
    }

    public void setCantidadASacar(Integer cantidadASacar) {
        this.cantidadASacar = cantidadASacar;
    }

    public String getRespaldoImagen() {
        return respaldoImagen;
    }

    public void setRespaldoImagen(String respaldoImagen) {
        this.respaldoImagen = respaldoImagen;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public CuentaSitioDTO getCuentaSitio() {
        return cuentaSitio;
    }

    public void setCuentaSitio(CuentaSitioDTO cuentaSitio) {
        this.cuentaSitio = cuentaSitio;
    }

    public MotivoSalidaDTO getMotivoSalida() {
        return motivoSalida;
    }

    public void setMotivoSalida(MotivoSalidaDTO motivoSalida) {
        this.motivoSalida = motivoSalida;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SalidaDTO)) {
            return false;
        }

        SalidaDTO salidaDTO = (SalidaDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, salidaDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SalidaDTO{" +
            "id=" + getId() +
            ", fechaCarga='" + getFechaCarga() + "'" +
            ", nombreExcel='" + getNombreExcel() + "'" +
            ", archivoExcel='" + getArchivoExcel() + "'" +
            ", cantidadASacar=" + getCantidadASacar() +
            ", respaldoImagen='" + getRespaldoImagen() + "'" +
            ", observaciones='" + getObservaciones() + "'" +
            ", cuentaSitio=" + getCuentaSitio() +
            ", motivoSalida=" + getMotivoSalida() +
            "}";
    }
}

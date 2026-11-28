package com.mycompany.datastock.domain;

import static com.mycompany.datastock.domain.CuentaSitioTestSamples.*;
import static com.mycompany.datastock.domain.MotivoSalidaTestSamples.*;
import static com.mycompany.datastock.domain.ProductoSitioSalidaTestSamples.*;
import static com.mycompany.datastock.domain.SalidaTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.datastock.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class SalidaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Salida.class);
        Salida salida1 = getSalidaSample1();
        Salida salida2 = new Salida();
        assertThat(salida1).isNotEqualTo(salida2);

        salida2.setId(salida1.getId());
        assertThat(salida1).isEqualTo(salida2);

        salida2 = getSalidaSample2();
        assertThat(salida1).isNotEqualTo(salida2);
    }

    @Test
    void cuentaSitioTest() {
        Salida salida = getSalidaRandomSampleGenerator();
        CuentaSitio cuentaSitioBack = getCuentaSitioRandomSampleGenerator();

        salida.setCuentaSitio(cuentaSitioBack);
        assertThat(salida.getCuentaSitio()).isEqualTo(cuentaSitioBack);

        salida.cuentaSitio(null);
        assertThat(salida.getCuentaSitio()).isNull();
    }

    @Test
    void motivoSalidaTest() {
        Salida salida = getSalidaRandomSampleGenerator();
        MotivoSalida motivoSalidaBack = getMotivoSalidaRandomSampleGenerator();

        salida.setMotivoSalida(motivoSalidaBack);
        assertThat(salida.getMotivoSalida()).isEqualTo(motivoSalidaBack);

        salida.motivoSalida(null);
        assertThat(salida.getMotivoSalida()).isNull();
    }

    @Test
    void productosSitioSalidaTest() {
        Salida salida = getSalidaRandomSampleGenerator();
        ProductoSitioSalida productoSitioSalidaBack = getProductoSitioSalidaRandomSampleGenerator();

        salida.addProductosSitioSalida(productoSitioSalidaBack);
        assertThat(salida.getProductosSitioSalidas()).containsOnly(productoSitioSalidaBack);
        assertThat(productoSitioSalidaBack.getSalida()).isEqualTo(salida);

        salida.removeProductosSitioSalida(productoSitioSalidaBack);
        assertThat(salida.getProductosSitioSalidas()).doesNotContain(productoSitioSalidaBack);
        assertThat(productoSitioSalidaBack.getSalida()).isNull();

        salida.productosSitioSalidas(new HashSet<>(Set.of(productoSitioSalidaBack)));
        assertThat(salida.getProductosSitioSalidas()).containsOnly(productoSitioSalidaBack);
        assertThat(productoSitioSalidaBack.getSalida()).isEqualTo(salida);

        salida.setProductosSitioSalidas(new HashSet<>());
        assertThat(salida.getProductosSitioSalidas()).doesNotContain(productoSitioSalidaBack);
        assertThat(productoSitioSalidaBack.getSalida()).isNull();
    }
}

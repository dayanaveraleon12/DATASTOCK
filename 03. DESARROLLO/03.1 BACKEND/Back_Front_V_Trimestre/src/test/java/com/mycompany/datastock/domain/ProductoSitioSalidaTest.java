package com.mycompany.datastock.domain;

import static com.mycompany.datastock.domain.ProductoSitioSalidaTestSamples.*;
import static com.mycompany.datastock.domain.ProductoSitioTestSamples.*;
import static com.mycompany.datastock.domain.SalidaTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.datastock.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProductoSitioSalidaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProductoSitioSalida.class);
        ProductoSitioSalida productoSitioSalida1 = getProductoSitioSalidaSample1();
        ProductoSitioSalida productoSitioSalida2 = new ProductoSitioSalida();
        assertThat(productoSitioSalida1).isNotEqualTo(productoSitioSalida2);

        productoSitioSalida2.setId(productoSitioSalida1.getId());
        assertThat(productoSitioSalida1).isEqualTo(productoSitioSalida2);

        productoSitioSalida2 = getProductoSitioSalidaSample2();
        assertThat(productoSitioSalida1).isNotEqualTo(productoSitioSalida2);
    }

    @Test
    void productoSitioTest() {
        ProductoSitioSalida productoSitioSalida = getProductoSitioSalidaRandomSampleGenerator();
        ProductoSitio productoSitioBack = getProductoSitioRandomSampleGenerator();

        productoSitioSalida.setProductoSitio(productoSitioBack);
        assertThat(productoSitioSalida.getProductoSitio()).isEqualTo(productoSitioBack);

        productoSitioSalida.productoSitio(null);
        assertThat(productoSitioSalida.getProductoSitio()).isNull();
    }

    @Test
    void salidaTest() {
        ProductoSitioSalida productoSitioSalida = getProductoSitioSalidaRandomSampleGenerator();
        Salida salidaBack = getSalidaRandomSampleGenerator();

        productoSitioSalida.setSalida(salidaBack);
        assertThat(productoSitioSalida.getSalida()).isEqualTo(salidaBack);

        productoSitioSalida.salida(null);
        assertThat(productoSitioSalida.getSalida()).isNull();
    }
}

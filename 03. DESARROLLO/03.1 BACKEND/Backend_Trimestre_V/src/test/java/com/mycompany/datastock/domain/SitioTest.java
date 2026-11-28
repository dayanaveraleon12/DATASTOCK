package com.mycompany.datastock.domain;

import static com.mycompany.datastock.domain.CuentaSitioTestSamples.*;
import static com.mycompany.datastock.domain.ProductoSitioTestSamples.*;
import static com.mycompany.datastock.domain.RemisionTestSamples.*;
import static com.mycompany.datastock.domain.SitioTestSamples.*;
import static com.mycompany.datastock.domain.TrasladoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.datastock.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class SitioTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Sitio.class);
        Sitio sitio1 = getSitioSample1();
        Sitio sitio2 = new Sitio();
        assertThat(sitio1).isNotEqualTo(sitio2);

        sitio2.setId(sitio1.getId());
        assertThat(sitio1).isEqualTo(sitio2);

        sitio2 = getSitioSample2();
        assertThat(sitio1).isNotEqualTo(sitio2);
    }

    @Test
    void productosSitioTest() {
        Sitio sitio = getSitioRandomSampleGenerator();
        ProductoSitio productoSitioBack = getProductoSitioRandomSampleGenerator();

        sitio.addProductosSitio(productoSitioBack);
        assertThat(sitio.getProductosSitios()).containsOnly(productoSitioBack);
        assertThat(productoSitioBack.getSitio()).isEqualTo(sitio);

        sitio.removeProductosSitio(productoSitioBack);
        assertThat(sitio.getProductosSitios()).doesNotContain(productoSitioBack);
        assertThat(productoSitioBack.getSitio()).isNull();

        sitio.productosSitios(new HashSet<>(Set.of(productoSitioBack)));
        assertThat(sitio.getProductosSitios()).containsOnly(productoSitioBack);
        assertThat(productoSitioBack.getSitio()).isEqualTo(sitio);

        sitio.setProductosSitios(new HashSet<>());
        assertThat(sitio.getProductosSitios()).doesNotContain(productoSitioBack);
        assertThat(productoSitioBack.getSitio()).isNull();
    }

    @Test
    void cuentasSitioTest() {
        Sitio sitio = getSitioRandomSampleGenerator();
        CuentaSitio cuentaSitioBack = getCuentaSitioRandomSampleGenerator();

        sitio.addCuentasSitio(cuentaSitioBack);
        assertThat(sitio.getCuentasSitios()).containsOnly(cuentaSitioBack);
        assertThat(cuentaSitioBack.getSitio()).isEqualTo(sitio);

        sitio.removeCuentasSitio(cuentaSitioBack);
        assertThat(sitio.getCuentasSitios()).doesNotContain(cuentaSitioBack);
        assertThat(cuentaSitioBack.getSitio()).isNull();

        sitio.cuentasSitios(new HashSet<>(Set.of(cuentaSitioBack)));
        assertThat(sitio.getCuentasSitios()).containsOnly(cuentaSitioBack);
        assertThat(cuentaSitioBack.getSitio()).isEqualTo(sitio);

        sitio.setCuentasSitios(new HashSet<>());
        assertThat(sitio.getCuentasSitios()).doesNotContain(cuentaSitioBack);
        assertThat(cuentaSitioBack.getSitio()).isNull();
    }

    @Test
    void remisionesDestinoTest() {
        Sitio sitio = getSitioRandomSampleGenerator();
        Remision remisionBack = getRemisionRandomSampleGenerator();

        sitio.addRemisionesDestino(remisionBack);
        assertThat(sitio.getRemisionesDestinos()).containsOnly(remisionBack);
        assertThat(remisionBack.getSitioDestino()).isEqualTo(sitio);

        sitio.removeRemisionesDestino(remisionBack);
        assertThat(sitio.getRemisionesDestinos()).doesNotContain(remisionBack);
        assertThat(remisionBack.getSitioDestino()).isNull();

        sitio.remisionesDestinos(new HashSet<>(Set.of(remisionBack)));
        assertThat(sitio.getRemisionesDestinos()).containsOnly(remisionBack);
        assertThat(remisionBack.getSitioDestino()).isEqualTo(sitio);

        sitio.setRemisionesDestinos(new HashSet<>());
        assertThat(sitio.getRemisionesDestinos()).doesNotContain(remisionBack);
        assertThat(remisionBack.getSitioDestino()).isNull();
    }

    @Test
    void trasladosDestinoTest() {
        Sitio sitio = getSitioRandomSampleGenerator();
        Traslado trasladoBack = getTrasladoRandomSampleGenerator();

        sitio.addTrasladosDestino(trasladoBack);
        assertThat(sitio.getTrasladosDestinos()).containsOnly(trasladoBack);
        assertThat(trasladoBack.getSitioDestino()).isEqualTo(sitio);

        sitio.removeTrasladosDestino(trasladoBack);
        assertThat(sitio.getTrasladosDestinos()).doesNotContain(trasladoBack);
        assertThat(trasladoBack.getSitioDestino()).isNull();

        sitio.trasladosDestinos(new HashSet<>(Set.of(trasladoBack)));
        assertThat(sitio.getTrasladosDestinos()).containsOnly(trasladoBack);
        assertThat(trasladoBack.getSitioDestino()).isEqualTo(sitio);

        sitio.setTrasladosDestinos(new HashSet<>());
        assertThat(sitio.getTrasladosDestinos()).doesNotContain(trasladoBack);
        assertThat(trasladoBack.getSitioDestino()).isNull();
    }
}

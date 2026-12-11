package com.mycompany.datastock.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.datastock.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProductoSitioSalidaDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProductoSitioSalidaDTO.class);
        ProductoSitioSalidaDTO productoSitioSalidaDTO1 = new ProductoSitioSalidaDTO();
        productoSitioSalidaDTO1.setId(1L);
        ProductoSitioSalidaDTO productoSitioSalidaDTO2 = new ProductoSitioSalidaDTO();
        assertThat(productoSitioSalidaDTO1).isNotEqualTo(productoSitioSalidaDTO2);
        productoSitioSalidaDTO2.setId(productoSitioSalidaDTO1.getId());
        assertThat(productoSitioSalidaDTO1).isEqualTo(productoSitioSalidaDTO2);
        productoSitioSalidaDTO2.setId(2L);
        assertThat(productoSitioSalidaDTO1).isNotEqualTo(productoSitioSalidaDTO2);
        productoSitioSalidaDTO1.setId(null);
        assertThat(productoSitioSalidaDTO1).isNotEqualTo(productoSitioSalidaDTO2);
    }
}

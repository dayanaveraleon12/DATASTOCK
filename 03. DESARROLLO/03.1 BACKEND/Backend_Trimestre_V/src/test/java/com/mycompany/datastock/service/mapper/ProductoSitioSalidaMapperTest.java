package com.mycompany.datastock.service.mapper;

import static com.mycompany.datastock.domain.ProductoSitioSalidaAsserts.*;
import static com.mycompany.datastock.domain.ProductoSitioSalidaTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProductoSitioSalidaMapperTest {

    private ProductoSitioSalidaMapper productoSitioSalidaMapper;

    @BeforeEach
    void setUp() {
        productoSitioSalidaMapper = new ProductoSitioSalidaMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getProductoSitioSalidaSample1();
        var actual = productoSitioSalidaMapper.toEntity(productoSitioSalidaMapper.toDto(expected));
        assertProductoSitioSalidaAllPropertiesEquals(expected, actual);
    }
}

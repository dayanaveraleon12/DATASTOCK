package com.mycompany.datastock.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class ProductoSitioSalidaTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ProductoSitioSalida getProductoSitioSalidaSample1() {
        return new ProductoSitioSalida().id(1L);
    }

    public static ProductoSitioSalida getProductoSitioSalidaSample2() {
        return new ProductoSitioSalida().id(2L);
    }

    public static ProductoSitioSalida getProductoSitioSalidaRandomSampleGenerator() {
        return new ProductoSitioSalida().id(longCount.incrementAndGet());
    }
}

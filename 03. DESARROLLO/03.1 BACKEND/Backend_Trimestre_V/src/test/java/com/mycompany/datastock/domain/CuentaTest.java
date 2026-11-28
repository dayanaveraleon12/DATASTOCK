package com.mycompany.datastock.domain;

import static com.mycompany.datastock.domain.CuentaSitioTestSamples.*;
import static com.mycompany.datastock.domain.CuentaTestSamples.*;
import static com.mycompany.datastock.domain.TipoDocumentoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.datastock.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class CuentaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Cuenta.class);
        Cuenta cuenta1 = getCuentaSample1();
        Cuenta cuenta2 = new Cuenta();
        assertThat(cuenta1).isNotEqualTo(cuenta2);

        cuenta2.setId(cuenta1.getId());
        assertThat(cuenta1).isEqualTo(cuenta2);

        cuenta2 = getCuentaSample2();
        assertThat(cuenta1).isNotEqualTo(cuenta2);
    }

    @Test
    void tipoDocumentoTest() {
        Cuenta cuenta = getCuentaRandomSampleGenerator();
        TipoDocumento tipoDocumentoBack = getTipoDocumentoRandomSampleGenerator();

        cuenta.setTipoDocumento(tipoDocumentoBack);
        assertThat(cuenta.getTipoDocumento()).isEqualTo(tipoDocumentoBack);

        cuenta.tipoDocumento(null);
        assertThat(cuenta.getTipoDocumento()).isNull();
    }

    @Test
    void cuentasSitioTest() {
        Cuenta cuenta = getCuentaRandomSampleGenerator();
        CuentaSitio cuentaSitioBack = getCuentaSitioRandomSampleGenerator();

        cuenta.addCuentasSitio(cuentaSitioBack);
        assertThat(cuenta.getCuentasSitios()).containsOnly(cuentaSitioBack);
        assertThat(cuentaSitioBack.getCuenta()).isEqualTo(cuenta);

        cuenta.removeCuentasSitio(cuentaSitioBack);
        assertThat(cuenta.getCuentasSitios()).doesNotContain(cuentaSitioBack);
        assertThat(cuentaSitioBack.getCuenta()).isNull();

        cuenta.cuentasSitios(new HashSet<>(Set.of(cuentaSitioBack)));
        assertThat(cuenta.getCuentasSitios()).containsOnly(cuentaSitioBack);
        assertThat(cuentaSitioBack.getCuenta()).isEqualTo(cuenta);

        cuenta.setCuentasSitios(new HashSet<>());
        assertThat(cuenta.getCuentasSitios()).doesNotContain(cuentaSitioBack);
        assertThat(cuentaSitioBack.getCuenta()).isNull();
    }
}

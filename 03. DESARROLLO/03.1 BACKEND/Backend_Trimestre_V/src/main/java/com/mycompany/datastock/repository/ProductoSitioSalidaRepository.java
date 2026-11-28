package com.mycompany.datastock.repository;

import com.mycompany.datastock.domain.ProductoSitioSalida;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ProductoSitioSalida entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ProductoSitioSalidaRepository extends JpaRepository<ProductoSitioSalida, Long> {}

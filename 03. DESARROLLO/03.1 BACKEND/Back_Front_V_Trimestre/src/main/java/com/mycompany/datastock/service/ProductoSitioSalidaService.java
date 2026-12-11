package com.mycompany.datastock.service;

import com.mycompany.datastock.service.dto.ProductoSitioSalidaDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.mycompany.datastock.domain.ProductoSitioSalida}.
 */
public interface ProductoSitioSalidaService {
    /**
     * Save a productoSitioSalida.
     *
     * @param productoSitioSalidaDTO the entity to save.
     * @return the persisted entity.
     */
    ProductoSitioSalidaDTO save(ProductoSitioSalidaDTO productoSitioSalidaDTO);

    /**
     * Updates a productoSitioSalida.
     *
     * @param productoSitioSalidaDTO the entity to update.
     * @return the persisted entity.
     */
    ProductoSitioSalidaDTO update(ProductoSitioSalidaDTO productoSitioSalidaDTO);

    /**
     * Partially updates a productoSitioSalida.
     *
     * @param productoSitioSalidaDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ProductoSitioSalidaDTO> partialUpdate(ProductoSitioSalidaDTO productoSitioSalidaDTO);

    /**
     * Get all the productoSitioSalidas.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ProductoSitioSalidaDTO> findAll(Pageable pageable);

    /**
     * Get the "id" productoSitioSalida.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ProductoSitioSalidaDTO> findOne(Long id);

    /**
     * Delete the "id" productoSitioSalida.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}

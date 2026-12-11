package com.mycompany.datastock.service.impl;

import com.mycompany.datastock.domain.ProductoSitioSalida;
import com.mycompany.datastock.repository.ProductoSitioSalidaRepository;
import com.mycompany.datastock.service.ProductoSitioSalidaService;
import com.mycompany.datastock.service.dto.ProductoSitioSalidaDTO;
import com.mycompany.datastock.service.mapper.ProductoSitioSalidaMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.datastock.domain.ProductoSitioSalida}.
 */
@Service
@Transactional
public class ProductoSitioSalidaServiceImpl implements ProductoSitioSalidaService {

    private static final Logger LOG = LoggerFactory.getLogger(ProductoSitioSalidaServiceImpl.class);

    private final ProductoSitioSalidaRepository productoSitioSalidaRepository;

    private final ProductoSitioSalidaMapper productoSitioSalidaMapper;

    public ProductoSitioSalidaServiceImpl(
        ProductoSitioSalidaRepository productoSitioSalidaRepository,
        ProductoSitioSalidaMapper productoSitioSalidaMapper
    ) {
        this.productoSitioSalidaRepository = productoSitioSalidaRepository;
        this.productoSitioSalidaMapper = productoSitioSalidaMapper;
    }

    @Override
    public ProductoSitioSalidaDTO save(ProductoSitioSalidaDTO productoSitioSalidaDTO) {
        LOG.debug("Request to save ProductoSitioSalida : {}", productoSitioSalidaDTO);
        ProductoSitioSalida productoSitioSalida = productoSitioSalidaMapper.toEntity(productoSitioSalidaDTO);
        productoSitioSalida = productoSitioSalidaRepository.save(productoSitioSalida);
        return productoSitioSalidaMapper.toDto(productoSitioSalida);
    }

    @Override
    public ProductoSitioSalidaDTO update(ProductoSitioSalidaDTO productoSitioSalidaDTO) {
        LOG.debug("Request to update ProductoSitioSalida : {}", productoSitioSalidaDTO);
        ProductoSitioSalida productoSitioSalida = productoSitioSalidaMapper.toEntity(productoSitioSalidaDTO);
        productoSitioSalida = productoSitioSalidaRepository.save(productoSitioSalida);
        return productoSitioSalidaMapper.toDto(productoSitioSalida);
    }

    @Override
    public Optional<ProductoSitioSalidaDTO> partialUpdate(ProductoSitioSalidaDTO productoSitioSalidaDTO) {
        LOG.debug("Request to partially update ProductoSitioSalida : {}", productoSitioSalidaDTO);

        return productoSitioSalidaRepository
            .findById(productoSitioSalidaDTO.getId())
            .map(existingProductoSitioSalida -> {
                productoSitioSalidaMapper.partialUpdate(existingProductoSitioSalida, productoSitioSalidaDTO);

                return existingProductoSitioSalida;
            })
            .map(productoSitioSalidaRepository::save)
            .map(productoSitioSalidaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductoSitioSalidaDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all ProductoSitioSalidas");
        return productoSitioSalidaRepository.findAll(pageable).map(productoSitioSalidaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProductoSitioSalidaDTO> findOne(Long id) {
        LOG.debug("Request to get ProductoSitioSalida : {}", id);
        return productoSitioSalidaRepository.findById(id).map(productoSitioSalidaMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ProductoSitioSalida : {}", id);
        productoSitioSalidaRepository.deleteById(id);
    }
}

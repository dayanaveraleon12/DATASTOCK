package com.mycompany.datastock.web.rest;

import com.mycompany.datastock.repository.ProductoSitioSalidaRepository;
import com.mycompany.datastock.security.AuthoritiesConstants;
import com.mycompany.datastock.service.ProductoSitioSalidaService;
import com.mycompany.datastock.service.dto.ProductoSitioSalidaDTO;
import com.mycompany.datastock.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.mycompany.datastock.domain.ProductoSitioSalida}.
 */
@RestController
@RequestMapping("/api/producto-sitio-salidas")
public class ProductoSitioSalidaResource {

    private static final Logger LOG = LoggerFactory.getLogger(ProductoSitioSalidaResource.class);

    private static final String ENTITY_NAME = "productoSitioSalida";

    @Value("${jhipster.clientApp.name:datastock}")
    private String applicationName;

    private final ProductoSitioSalidaService productoSitioSalidaService;

    private final ProductoSitioSalidaRepository productoSitioSalidaRepository;

    public ProductoSitioSalidaResource(
        ProductoSitioSalidaService productoSitioSalidaService,
        ProductoSitioSalidaRepository productoSitioSalidaRepository
    ) {
        this.productoSitioSalidaService = productoSitioSalidaService;
        this.productoSitioSalidaRepository = productoSitioSalidaRepository;
    }

    /**
     * {@code POST  /producto-sitio-salidas} : Create a new productoSitioSalida.
     *
     * @param productoSitioSalidaDTO the productoSitioSalidaDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new productoSitioSalidaDTO, or with status {@code 400 (Bad Request)} if the productoSitioSalida already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    @PreAuthorize("hasAuthority(\"" + AuthoritiesConstants.EMPRESARIO + "\") or hasAuthority(\"" + AuthoritiesConstants.ADMIN + "\") or hasAuthority(\"" + AuthoritiesConstants.BODEGA + "\")")
    public ResponseEntity<ProductoSitioSalidaDTO> createProductoSitioSalida(
        @Valid @RequestBody ProductoSitioSalidaDTO productoSitioSalidaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save ProductoSitioSalida : {}", productoSitioSalidaDTO);
        if (productoSitioSalidaDTO.getId() != null) {
            throw new BadRequestAlertException("A new productoSitioSalida cannot already have an ID", ENTITY_NAME, "idexists");
        }
        productoSitioSalidaDTO = productoSitioSalidaService.save(productoSitioSalidaDTO);
        return ResponseEntity.created(new URI("/api/producto-sitio-salidas/" + productoSitioSalidaDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, productoSitioSalidaDTO.getId().toString()))
            .body(productoSitioSalidaDTO);
    }

    /**
     * {@code PUT  /producto-sitio-salidas/:id} : Updates an existing productoSitioSalida.
     *
     * @param id the id of the productoSitioSalidaDTO to save.
     * @param productoSitioSalidaDTO the productoSitioSalidaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated productoSitioSalidaDTO,
     * or with status {@code 400 (Bad Request)} if the productoSitioSalidaDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the productoSitioSalidaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority(\"" + AuthoritiesConstants.EMPRESARIO + "\") or hasAuthority(\"" + AuthoritiesConstants.ADMIN + "\") or hasAuthority(\"" + AuthoritiesConstants.BODEGA + "\")")
    public ResponseEntity<ProductoSitioSalidaDTO> updateProductoSitioSalida(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ProductoSitioSalidaDTO productoSitioSalidaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ProductoSitioSalida : {}, {}", id, productoSitioSalidaDTO);
        if (productoSitioSalidaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, productoSitioSalidaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!productoSitioSalidaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        productoSitioSalidaDTO = productoSitioSalidaService.update(productoSitioSalidaDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, productoSitioSalidaDTO.getId().toString()))
            .body(productoSitioSalidaDTO);
    }

    /**
     * {@code PATCH  /producto-sitio-salidas/:id} : Partial updates given fields of an existing productoSitioSalida, field will ignore if it is null
     *
     * @param id the id of the productoSitioSalidaDTO to save.
     * @param productoSitioSalidaDTO the productoSitioSalidaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated productoSitioSalidaDTO,
     * or with status {@code 400 (Bad Request)} if the productoSitioSalidaDTO is not valid,
     * or with status {@code 404 (Not Found)} if the productoSitioSalidaDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the productoSitioSalidaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAuthority(\"" + AuthoritiesConstants.EMPRESARIO + "\") or hasAuthority(\"" + AuthoritiesConstants.ADMIN + "\") or hasAuthority(\"" + AuthoritiesConstants.EMPLEADO + "\") or hasAuthority(\"" + AuthoritiesConstants.BODEGA + "\")")
    public ResponseEntity<ProductoSitioSalidaDTO> partialUpdateProductoSitioSalida(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ProductoSitioSalidaDTO productoSitioSalidaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ProductoSitioSalida : {}, {}", id, productoSitioSalidaDTO);
        if (productoSitioSalidaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, productoSitioSalidaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!productoSitioSalidaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ProductoSitioSalidaDTO> result = productoSitioSalidaService.partialUpdate(productoSitioSalidaDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, productoSitioSalidaDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /producto-sitio-salidas} : get all the Producto Sitio Salidas.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Producto Sitio Salidas in body.
     */
    @GetMapping("")
    @PreAuthorize("hasAuthority(\"" + AuthoritiesConstants.EMPRESARIO + "\") or hasAuthority(\"" + AuthoritiesConstants.ADMIN + "\") or hasAuthority(\"" + AuthoritiesConstants.BODEGA + "\")")
    public ResponseEntity<List<ProductoSitioSalidaDTO>> getAllProductoSitioSalidas(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get a page of ProductoSitioSalidas");
        Page<ProductoSitioSalidaDTO> page = productoSitioSalidaService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /producto-sitio-salidas/:id} : get the "id" productoSitioSalida.
     *
     * @param id the id of the productoSitioSalidaDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the productoSitioSalidaDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority(\"" + AuthoritiesConstants.EMPRESARIO + "\") or hasAuthority(\"" + AuthoritiesConstants.ADMIN + "\") or hasAuthority(\"" + AuthoritiesConstants.BODEGA + "\")")
    public ResponseEntity<ProductoSitioSalidaDTO> getProductoSitioSalida(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ProductoSitioSalida : {}", id);
        Optional<ProductoSitioSalidaDTO> productoSitioSalidaDTO = productoSitioSalidaService.findOne(id);
        return ResponseUtil.wrapOrNotFound(productoSitioSalidaDTO);
    }

    /**
     * {@code DELETE  /producto-sitio-salidas/:id} : delete the "id" productoSitioSalida.
     *
     * @param id the id of the productoSitioSalidaDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority(\"" + AuthoritiesConstants.EMPRESARIO + "\") or hasAuthority(\"" + AuthoritiesConstants.ADMIN + "\") or hasAuthority(\"" + AuthoritiesConstants.BODEGA + "\")")
    public ResponseEntity<Void> deleteProductoSitioSalida(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ProductoSitioSalida : {}", id);
        productoSitioSalidaService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}

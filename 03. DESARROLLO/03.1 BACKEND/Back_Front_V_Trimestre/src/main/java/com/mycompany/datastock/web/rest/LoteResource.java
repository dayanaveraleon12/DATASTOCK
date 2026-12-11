package com.mycompany.datastock.web.rest;

import com.mycompany.datastock.repository.LoteRepository;
import com.mycompany.datastock.security.AuthoritiesConstants;
import com.mycompany.datastock.service.LoteService;
import com.mycompany.datastock.service.dto.LoteDTO;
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
 * REST controller for managing {@link com.mycompany.datastock.domain.Lote}.
 */
@RestController
@RequestMapping("/api/lotes")
public class LoteResource {

    private static final Logger LOG = LoggerFactory.getLogger(LoteResource.class);

    private static final String ENTITY_NAME = "lote";

    @Value("${jhipster.clientApp.name:datastock}")
    private String applicationName;

    private final LoteService loteService;

    private final LoteRepository loteRepository;

    public LoteResource(LoteService loteService, LoteRepository loteRepository) {
        this.loteService = loteService;
        this.loteRepository = loteRepository;
    }

    /**
     * {@code POST  /lotes} : Create a new lote.
     *
     * @param loteDTO the loteDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new loteDTO, or with status {@code 400 (Bad Request)} if the lote already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    @PreAuthorize("hasAuthority(\"" + AuthoritiesConstants.EMPRESARIO + "\") or hasAuthority(\"" + AuthoritiesConstants.ADMIN + "\") or hasAuthority(\"" + AuthoritiesConstants.BODEGA + "\")")
    public ResponseEntity<LoteDTO> createLote(@Valid @RequestBody LoteDTO loteDTO) throws URISyntaxException {
        LOG.debug("REST request to save Lote : {}", loteDTO);
        if (loteDTO.getId() != null) {
            throw new BadRequestAlertException("A new lote cannot already have an ID", ENTITY_NAME, "idexists");
        }
        loteDTO = loteService.save(loteDTO);
        return ResponseEntity.created(new URI("/api/lotes/" + loteDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, loteDTO.getId().toString()))
            .body(loteDTO);
    }

    /**
     * {@code PUT  /lotes/:id} : Updates an existing lote.
     *
     * @param id the id of the loteDTO to save.
     * @param loteDTO the loteDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated loteDTO,
     * or with status {@code 400 (Bad Request)} if the loteDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the loteDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority(\"" + AuthoritiesConstants.EMPRESARIO + "\") or hasAuthority(\"" + AuthoritiesConstants.ADMIN + "\") or hasAuthority(\"" + AuthoritiesConstants.BODEGA + "\")")
    public ResponseEntity<LoteDTO> updateLote(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody LoteDTO loteDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Lote : {}, {}", id, loteDTO);
        if (loteDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, loteDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!loteRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        loteDTO = loteService.update(loteDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, loteDTO.getId().toString()))
            .body(loteDTO);
    }

    /**
     * {@code PATCH  /lotes/:id} : Partial updates given fields of an existing lote, field will ignore if it is null
     *
     * @param id the id of the loteDTO to save.
     * @param loteDTO the loteDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated loteDTO,
     * or with status {@code 400 (Bad Request)} if the loteDTO is not valid,
     * or with status {@code 404 (Not Found)} if the loteDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the loteDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAuthority(\"" + AuthoritiesConstants.EMPRESARIO + "\") or hasAuthority(\"" + AuthoritiesConstants.ADMIN + "\") or hasAuthority(\"" + AuthoritiesConstants.BODEGA + "\")")
    public ResponseEntity<LoteDTO> partialUpdateLote(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody LoteDTO loteDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update Lote : {}, {}", id, loteDTO);
        if (loteDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, loteDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!loteRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<LoteDTO> result = loteService.partialUpdate(loteDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, loteDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /lotes} : get all the Lotes.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Lotes in body.
     */
    @GetMapping("")
    @PreAuthorize("hasAuthority(\"" + AuthoritiesConstants.EMPRESARIO + "\") or hasAuthority(\"" + AuthoritiesConstants.ADMIN + "\") or hasAuthority(\"" + AuthoritiesConstants.EMPLEADO + "\") or hasAuthority(\"" + AuthoritiesConstants.BODEGA + "\")")
    public ResponseEntity<List<LoteDTO>> getAllLotes(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of Lotes");
        Page<LoteDTO> page;
        if (eagerload) {
            page = loteService.findAllWithEagerRelationships(pageable);
        } else {
            page = loteService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /lotes/:id} : get the "id" lote.
     *
     * @param id the id of the loteDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the loteDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority(\"" + AuthoritiesConstants.EMPRESARIO + "\") or hasAuthority(\"" + AuthoritiesConstants.ADMIN + "\") or hasAuthority(\"" + AuthoritiesConstants.EMPLEADO + "\") or hasAuthority(\"" + AuthoritiesConstants.BODEGA + "\")")
    public ResponseEntity<LoteDTO> getLote(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Lote : {}", id);
        Optional<LoteDTO> loteDTO = loteService.findOne(id);
        return ResponseUtil.wrapOrNotFound(loteDTO);
    }

    /**
     * {@code DELETE  /lotes/:id} : delete the "id" lote.
     *
     * @param id the id of the loteDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority(\"" + AuthoritiesConstants.EMPRESARIO + "\") or hasAuthority(\"" + AuthoritiesConstants.ADMIN + "\") or hasAuthority(\"" + AuthoritiesConstants.BODEGA + "\")")
    public ResponseEntity<Void> deleteLote(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Lote : {}", id);
        loteService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}

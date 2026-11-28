package com.mycompany.datastock.web.rest;

import static com.mycompany.datastock.domain.ProductoSitioSalidaAsserts.*;
import static com.mycompany.datastock.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.datastock.IntegrationTest;
import com.mycompany.datastock.domain.ProductoSitio;
import com.mycompany.datastock.domain.ProductoSitioSalida;
import com.mycompany.datastock.domain.Salida;
import com.mycompany.datastock.repository.ProductoSitioSalidaRepository;
import com.mycompany.datastock.service.dto.ProductoSitioSalidaDTO;
import com.mycompany.datastock.service.mapper.ProductoSitioSalidaMapper;
import jakarta.persistence.EntityManager;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link ProductoSitioSalidaResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ProductoSitioSalidaResourceIT {

    private static final String ENTITY_API_URL = "/api/producto-sitio-salidas";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ProductoSitioSalidaRepository productoSitioSalidaRepository;

    @Autowired
    private ProductoSitioSalidaMapper productoSitioSalidaMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restProductoSitioSalidaMockMvc;

    private ProductoSitioSalida productoSitioSalida;

    private ProductoSitioSalida insertedProductoSitioSalida;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProductoSitioSalida createEntity(EntityManager em) {
        ProductoSitioSalida productoSitioSalida = new ProductoSitioSalida();
        // Add required entity
        ProductoSitio productoSitio;
        if (TestUtil.findAll(em, ProductoSitio.class).isEmpty()) {
            productoSitio = ProductoSitioResourceIT.createEntity(em);
            em.persist(productoSitio);
            em.flush();
        } else {
            productoSitio = TestUtil.findAll(em, ProductoSitio.class).getFirst();
        }
        productoSitioSalida.setProductoSitio(productoSitio);
        // Add required entity
        Salida salida;
        if (TestUtil.findAll(em, Salida.class).isEmpty()) {
            salida = SalidaResourceIT.createEntity(em);
            em.persist(salida);
            em.flush();
        } else {
            salida = TestUtil.findAll(em, Salida.class).getFirst();
        }
        productoSitioSalida.setSalida(salida);
        return productoSitioSalida;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProductoSitioSalida createUpdatedEntity(EntityManager em) {
        ProductoSitioSalida updatedProductoSitioSalida = new ProductoSitioSalida();
        // Add required entity
        ProductoSitio productoSitio;
        if (TestUtil.findAll(em, ProductoSitio.class).isEmpty()) {
            productoSitio = ProductoSitioResourceIT.createUpdatedEntity(em);
            em.persist(productoSitio);
            em.flush();
        } else {
            productoSitio = TestUtil.findAll(em, ProductoSitio.class).getFirst();
        }
        updatedProductoSitioSalida.setProductoSitio(productoSitio);
        // Add required entity
        Salida salida;
        if (TestUtil.findAll(em, Salida.class).isEmpty()) {
            salida = SalidaResourceIT.createUpdatedEntity(em);
            em.persist(salida);
            em.flush();
        } else {
            salida = TestUtil.findAll(em, Salida.class).getFirst();
        }
        updatedProductoSitioSalida.setSalida(salida);
        return updatedProductoSitioSalida;
    }

    @BeforeEach
    void initTest() {
        productoSitioSalida = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedProductoSitioSalida != null) {
            productoSitioSalidaRepository.delete(insertedProductoSitioSalida);
            insertedProductoSitioSalida = null;
        }
    }

    @Test
    @Transactional
    void createProductoSitioSalida() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ProductoSitioSalida
        ProductoSitioSalidaDTO productoSitioSalidaDTO = productoSitioSalidaMapper.toDto(productoSitioSalida);
        var returnedProductoSitioSalidaDTO = om.readValue(
            restProductoSitioSalidaMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productoSitioSalidaDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ProductoSitioSalidaDTO.class
        );

        // Validate the ProductoSitioSalida in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedProductoSitioSalida = productoSitioSalidaMapper.toEntity(returnedProductoSitioSalidaDTO);
        assertProductoSitioSalidaUpdatableFieldsEquals(
            returnedProductoSitioSalida,
            getPersistedProductoSitioSalida(returnedProductoSitioSalida)
        );

        insertedProductoSitioSalida = returnedProductoSitioSalida;
    }

    @Test
    @Transactional
    void createProductoSitioSalidaWithExistingId() throws Exception {
        // Create the ProductoSitioSalida with an existing ID
        productoSitioSalida.setId(1L);
        ProductoSitioSalidaDTO productoSitioSalidaDTO = productoSitioSalidaMapper.toDto(productoSitioSalida);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restProductoSitioSalidaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productoSitioSalidaDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ProductoSitioSalida in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllProductoSitioSalidas() throws Exception {
        // Initialize the database
        insertedProductoSitioSalida = productoSitioSalidaRepository.saveAndFlush(productoSitioSalida);

        // Get all the productoSitioSalidaList
        restProductoSitioSalidaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(productoSitioSalida.getId().intValue())));
    }

    @Test
    @Transactional
    void getProductoSitioSalida() throws Exception {
        // Initialize the database
        insertedProductoSitioSalida = productoSitioSalidaRepository.saveAndFlush(productoSitioSalida);

        // Get the productoSitioSalida
        restProductoSitioSalidaMockMvc
            .perform(get(ENTITY_API_URL_ID, productoSitioSalida.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(productoSitioSalida.getId().intValue()));
    }

    @Test
    @Transactional
    void getNonExistingProductoSitioSalida() throws Exception {
        // Get the productoSitioSalida
        restProductoSitioSalidaMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingProductoSitioSalida() throws Exception {
        // Initialize the database
        insertedProductoSitioSalida = productoSitioSalidaRepository.saveAndFlush(productoSitioSalida);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the productoSitioSalida
        ProductoSitioSalida updatedProductoSitioSalida = productoSitioSalidaRepository.findById(productoSitioSalida.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedProductoSitioSalida are not directly saved in db
        em.detach(updatedProductoSitioSalida);
        ProductoSitioSalidaDTO productoSitioSalidaDTO = productoSitioSalidaMapper.toDto(updatedProductoSitioSalida);

        restProductoSitioSalidaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, productoSitioSalidaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(productoSitioSalidaDTO))
            )
            .andExpect(status().isOk());

        // Validate the ProductoSitioSalida in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedProductoSitioSalidaToMatchAllProperties(updatedProductoSitioSalida);
    }

    @Test
    @Transactional
    void putNonExistingProductoSitioSalida() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productoSitioSalida.setId(longCount.incrementAndGet());

        // Create the ProductoSitioSalida
        ProductoSitioSalidaDTO productoSitioSalidaDTO = productoSitioSalidaMapper.toDto(productoSitioSalida);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProductoSitioSalidaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, productoSitioSalidaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(productoSitioSalidaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductoSitioSalida in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchProductoSitioSalida() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productoSitioSalida.setId(longCount.incrementAndGet());

        // Create the ProductoSitioSalida
        ProductoSitioSalidaDTO productoSitioSalidaDTO = productoSitioSalidaMapper.toDto(productoSitioSalida);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductoSitioSalidaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(productoSitioSalidaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductoSitioSalida in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamProductoSitioSalida() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productoSitioSalida.setId(longCount.incrementAndGet());

        // Create the ProductoSitioSalida
        ProductoSitioSalidaDTO productoSitioSalidaDTO = productoSitioSalidaMapper.toDto(productoSitioSalida);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductoSitioSalidaMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productoSitioSalidaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProductoSitioSalida in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateProductoSitioSalidaWithPatch() throws Exception {
        // Initialize the database
        insertedProductoSitioSalida = productoSitioSalidaRepository.saveAndFlush(productoSitioSalida);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the productoSitioSalida using partial update
        ProductoSitioSalida partialUpdatedProductoSitioSalida = new ProductoSitioSalida();
        partialUpdatedProductoSitioSalida.setId(productoSitioSalida.getId());

        restProductoSitioSalidaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProductoSitioSalida.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProductoSitioSalida))
            )
            .andExpect(status().isOk());

        // Validate the ProductoSitioSalida in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProductoSitioSalidaUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedProductoSitioSalida, productoSitioSalida),
            getPersistedProductoSitioSalida(productoSitioSalida)
        );
    }

    @Test
    @Transactional
    void fullUpdateProductoSitioSalidaWithPatch() throws Exception {
        // Initialize the database
        insertedProductoSitioSalida = productoSitioSalidaRepository.saveAndFlush(productoSitioSalida);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the productoSitioSalida using partial update
        ProductoSitioSalida partialUpdatedProductoSitioSalida = new ProductoSitioSalida();
        partialUpdatedProductoSitioSalida.setId(productoSitioSalida.getId());

        restProductoSitioSalidaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProductoSitioSalida.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProductoSitioSalida))
            )
            .andExpect(status().isOk());

        // Validate the ProductoSitioSalida in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProductoSitioSalidaUpdatableFieldsEquals(
            partialUpdatedProductoSitioSalida,
            getPersistedProductoSitioSalida(partialUpdatedProductoSitioSalida)
        );
    }

    @Test
    @Transactional
    void patchNonExistingProductoSitioSalida() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productoSitioSalida.setId(longCount.incrementAndGet());

        // Create the ProductoSitioSalida
        ProductoSitioSalidaDTO productoSitioSalidaDTO = productoSitioSalidaMapper.toDto(productoSitioSalida);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProductoSitioSalidaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, productoSitioSalidaDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(productoSitioSalidaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductoSitioSalida in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchProductoSitioSalida() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productoSitioSalida.setId(longCount.incrementAndGet());

        // Create the ProductoSitioSalida
        ProductoSitioSalidaDTO productoSitioSalidaDTO = productoSitioSalidaMapper.toDto(productoSitioSalida);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductoSitioSalidaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(productoSitioSalidaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductoSitioSalida in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamProductoSitioSalida() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productoSitioSalida.setId(longCount.incrementAndGet());

        // Create the ProductoSitioSalida
        ProductoSitioSalidaDTO productoSitioSalidaDTO = productoSitioSalidaMapper.toDto(productoSitioSalida);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductoSitioSalidaMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(productoSitioSalidaDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProductoSitioSalida in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteProductoSitioSalida() throws Exception {
        // Initialize the database
        insertedProductoSitioSalida = productoSitioSalidaRepository.saveAndFlush(productoSitioSalida);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the productoSitioSalida
        restProductoSitioSalidaMockMvc
            .perform(delete(ENTITY_API_URL_ID, productoSitioSalida.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return productoSitioSalidaRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected ProductoSitioSalida getPersistedProductoSitioSalida(ProductoSitioSalida productoSitioSalida) {
        return productoSitioSalidaRepository.findById(productoSitioSalida.getId()).orElseThrow();
    }

    protected void assertPersistedProductoSitioSalidaToMatchAllProperties(ProductoSitioSalida expectedProductoSitioSalida) {
        assertProductoSitioSalidaAllPropertiesEquals(
            expectedProductoSitioSalida,
            getPersistedProductoSitioSalida(expectedProductoSitioSalida)
        );
    }

    protected void assertPersistedProductoSitioSalidaToMatchUpdatableProperties(ProductoSitioSalida expectedProductoSitioSalida) {
        assertProductoSitioSalidaAllUpdatablePropertiesEquals(
            expectedProductoSitioSalida,
            getPersistedProductoSitioSalida(expectedProductoSitioSalida)
        );
    }
}

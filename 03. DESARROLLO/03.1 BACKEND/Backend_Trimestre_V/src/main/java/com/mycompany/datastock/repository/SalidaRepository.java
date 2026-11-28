package com.mycompany.datastock.repository;

import com.mycompany.datastock.domain.Salida;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Salida entity.
 */
@Repository
public interface SalidaRepository extends JpaRepository<Salida, Long> {
    default Optional<Salida> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Salida> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Salida> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select salida from Salida salida left join fetch salida.motivoSalida",
        countQuery = "select count(salida) from Salida salida"
    )
    Page<Salida> findAllWithToOneRelationships(Pageable pageable);

    @Query("select salida from Salida salida left join fetch salida.motivoSalida")
    List<Salida> findAllWithToOneRelationships();

    @Query("select salida from Salida salida left join fetch salida.motivoSalida where salida.id =:id")
    Optional<Salida> findOneWithToOneRelationships(@Param("id") Long id);
}

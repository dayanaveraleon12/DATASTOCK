package com.mycompany.datastock.service.mapper;

import com.mycompany.datastock.domain.ProductoSitio;
import com.mycompany.datastock.domain.ProductoSitioSalida;
import com.mycompany.datastock.domain.Salida;
import com.mycompany.datastock.service.dto.ProductoSitioDTO;
import com.mycompany.datastock.service.dto.ProductoSitioSalidaDTO;
import com.mycompany.datastock.service.dto.SalidaDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ProductoSitioSalida} and its DTO {@link ProductoSitioSalidaDTO}.
 */
@Mapper(componentModel = "spring")
public interface ProductoSitioSalidaMapper extends EntityMapper<ProductoSitioSalidaDTO, ProductoSitioSalida> {
    @Mapping(target = "productoSitio", source = "productoSitio", qualifiedByName = "productoSitioId")
    @Mapping(target = "salida", source = "salida", qualifiedByName = "salidaId")
    ProductoSitioSalidaDTO toDto(ProductoSitioSalida s);

    @Named("productoSitioId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ProductoSitioDTO toDtoProductoSitioId(ProductoSitio productoSitio);

    @Named("salidaId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    SalidaDTO toDtoSalidaId(Salida salida);
}

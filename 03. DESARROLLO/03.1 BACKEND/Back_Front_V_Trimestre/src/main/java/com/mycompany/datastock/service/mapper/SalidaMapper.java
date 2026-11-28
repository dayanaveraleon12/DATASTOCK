package com.mycompany.datastock.service.mapper;

import com.mycompany.datastock.domain.CuentaSitio;
import com.mycompany.datastock.domain.MotivoSalida;
import com.mycompany.datastock.domain.Salida;
import com.mycompany.datastock.service.dto.CuentaSitioDTO;
import com.mycompany.datastock.service.dto.MotivoSalidaDTO;
import com.mycompany.datastock.service.dto.SalidaDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Salida} and its DTO {@link SalidaDTO}.
 */
@Mapper(componentModel = "spring")
public interface SalidaMapper extends EntityMapper<SalidaDTO, Salida> {
    @Mapping(target = "cuentaSitio", source = "cuentaSitio", qualifiedByName = "cuentaSitioId")
    @Mapping(target = "motivoSalida", source = "motivoSalida", qualifiedByName = "motivoSalidaTipoMotivo")
    SalidaDTO toDto(Salida s);

    @Named("cuentaSitioId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    CuentaSitioDTO toDtoCuentaSitioId(CuentaSitio cuentaSitio);

    @Named("motivoSalidaTipoMotivo")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "tipoMotivo", source = "tipoMotivo")
    MotivoSalidaDTO toDtoMotivoSalidaTipoMotivo(MotivoSalida motivoSalida);
}

package hu.unideb.inf.konyvkolcsonzo.service.mapper;

import hu.unideb.inf.konyvkolcsonzo.data.entity.KategoriaEntity;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KategoriaDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface KategoriaMapper {

    KategoriaDto toDto(KategoriaEntity entity);
    List<KategoriaDto> toDtos(List<KategoriaEntity> entities);

    @Mapping(target = "konyvek", ignore = true) // Ha az entitásban 'eszkozok' a mező neve, írd át arra!
    KategoriaEntity toEntity(KategoriaDto dto);

    List<KategoriaEntity> toEntities(List<KategoriaDto> dtos);
}
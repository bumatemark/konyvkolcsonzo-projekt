package hu.unideb.inf.konyvkolcsonzo.service.mapper;

import hu.unideb.inf.konyvkolcsonzo.data.entity.KonyvEntity;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KonyvDisplayDto;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KonyvSaveDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface KonyvMapper {

    // Entity -> DisplayDto
    @Mapping(target = "kategoriaId", source = "kategoria.id")
    @Mapping(target = "kategoriaNev", source = "kategoria.nev")
    KonyvDisplayDto toDisplayDto(KonyvEntity entity);

    List<KonyvDisplayDto> toDisplayDtos(List<KonyvEntity> entities);

    // SaveDto -> Entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "kategoria.id", source = "kategoriaId")
    @Mapping(target = "kolcsonzesek", ignore = true)
    KonyvEntity toEntity(KonyvSaveDto dto);

    List<KonyvEntity> toEntities(List<KonyvSaveDto> dtos);
}
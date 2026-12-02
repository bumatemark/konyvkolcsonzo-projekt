package hu.unideb.inf.konyvkolcsonzo.service.mapper;

import hu.unideb.inf.konyvkolcsonzo.data.entity.FelhasznaloEntity;
import hu.unideb.inf.konyvkolcsonzo.data.entity.JogEntity;
import hu.unideb.inf.konyvkolcsonzo.service.dto.FelhasznaloDisplayDto;
import hu.unideb.inf.konyvkolcsonzo.service.dto.FelhasznaloSaveDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Collections;
import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring")
public interface FelhasznaloMapper {

    // Entity -> DisplayDto
    @Mapping(target = "jogok", expression = "java(mapJogok(entity.getJogok()))")
    FelhasznaloDisplayDto toDisplayDto(FelhasznaloEntity entity);

    List<FelhasznaloDisplayDto> toDisplayDtos(List<FelhasznaloEntity> entities);

    // SaveDto -> Entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "aktiv", ignore = true)
    @Mapping(target = "jogok", ignore = true)
    @Mapping(target = "kolcsonzesek", ignore = true)
    FelhasznaloEntity toEntity(FelhasznaloSaveDto dto);

    List<FelhasznaloEntity> toEntities(List<FelhasznaloSaveDto> dtos);

    // Segédmetódus: Set<JogEntity> -> List<String> (jogosultságok nevei)
    default List<String> mapJogok(Set<JogEntity> jogok) {
        if (jogok == null) {
            return Collections.emptyList();
        }
        return jogok.stream()
                .map(JogEntity::getMegnevezes)
                .toList();
    }
}
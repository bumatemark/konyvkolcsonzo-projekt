package hu.unideb.inf.konyvkolcsonzo.service.mapper;

import hu.unideb.inf.konyvkolcsonzo.data.entity.KolcsonzesEntity;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KolcsonzesDisplayDto;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KolcsonzesSaveDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface KolcsonzesMapper {

    // Entity -> DisplayDto
    @Mapping(target = "felhasznaloId", source = "felhasznalo.id")
    @Mapping(target = "felhasznalonev", source = "felhasznalo.felhasznalonev")
    @Mapping(target = "konyvId", source = "konyv.id")
    @Mapping(target = "konyvMegnevezes", source = "konyv.megnevezes")
    KolcsonzesDisplayDto toDisplayDto(KolcsonzesEntity entity);

    List<KolcsonzesDisplayDto> toDisplayDtos(List<KolcsonzesEntity> entities);

    // SaveDto -> Entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "felhasznalo.id", source = "felhasznaloId")
    @Mapping(target = "konyv.id", source = "konyvId")
    @Mapping(target = "kolcsonzesDatuma", ignore = true)
    @Mapping(target = "tenylegesVisszahozatal", ignore = true)
    @Mapping(target = "statusz", ignore = true)
    @Mapping(target = "kesedelmiDij", ignore = true)
    KolcsonzesEntity toEntity(KolcsonzesSaveDto dto);

    List<KolcsonzesEntity> toEntities(List<KolcsonzesSaveDto> dtos);
}
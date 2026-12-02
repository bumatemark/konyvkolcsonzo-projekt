package hu.unideb.inf.konyvkolcsonzo.service.mapper;

import hu.unideb.inf.konyvkolcsonzo.data.entity.KesedelmiDijEntity;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KesedelmiDijDisplayDto;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KesedelmiDijSaveDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface KesedelmiDijMapper {

    // Entity -> DisplayDto
    @Mapping(target = "kolcsonzesId", source = "kolcsonzes.id")
    KesedelmiDijDisplayDto toDisplayDto(KesedelmiDijEntity entity);

    List<KesedelmiDijDisplayDto> toDisplayDtos(List<KesedelmiDijEntity> entities);

    // SaveDto -> Entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "kolcsonzes.id", source = "kolcsonzesId")
    KesedelmiDijEntity toEntity(KesedelmiDijSaveDto dto);

    List<KesedelmiDijEntity> toEntities(List<KesedelmiDijSaveDto> dtos);
}
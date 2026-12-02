package hu.unideb.inf.konyvkolcsonzo.service.mapper;

import hu.unideb.inf.konyvkolcsonzo.data.entity.JogEntity;
import hu.unideb.inf.konyvkolcsonzo.service.dto.JogDto;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface JogMapper {

    JogDto toDto(JogEntity entity);
    List<JogDto> toDtos(List<JogEntity> entities);

    JogEntity toEntity(JogDto dto);
    List<JogEntity> toEntities(List<JogDto> dtos);
}
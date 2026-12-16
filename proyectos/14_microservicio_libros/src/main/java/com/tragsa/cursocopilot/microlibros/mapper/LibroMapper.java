package com.tragsa.cursocopilot.microlibros.mapper;

import org.mapstruct.Mapper;

import com.tragsa.cursocopilot.microlibros.dto.LibroDto;
import com.tragsa.cursocopilot.microlibros.entity.LibroEntity;

@Mapper(componentModel = "spring")
public interface LibroMapper {

    LibroDto toDto(LibroEntity libroEntity);

    default LibroEntity toEntity(LibroDto libroDto) {
        if (libroDto == null) {
            return null;
        }
        return new LibroEntity(
                libroDto.isbn(),
                libroDto.titulo(),
                libroDto.tematica(),
                libroDto.precio());
    }
}

package com.tragsa.cursocopilot.microlibros.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tragsa.cursocopilot.microlibros.dto.LibroDto;
import com.tragsa.cursocopilot.microlibros.entity.LibroEntity;
import com.tragsa.cursocopilot.microlibros.exception.LibroExistsException;
import com.tragsa.cursocopilot.microlibros.mapper.LibroMapper;
import com.tragsa.cursocopilot.microlibros.repository.LibrosRepository;

@Service
public class LibrosServiceImpl implements LibrosService {

    private final LibrosRepository librosRepository;
    private final LibroMapper libroMapper;

    public LibrosServiceImpl(LibrosRepository librosRepository, LibroMapper libroMapper) {
        this.librosRepository = librosRepository;
        this.libroMapper = libroMapper;
    }

    @Override
    public List<LibroDto> obtenerTodos() {
        return librosRepository.findAll()
                .stream()
                .map(libroMapper::toDto)
                .toList();
    }

    @Override
    public List<LibroDto> obtenerPorRangoPrecio(Double precioMinimo, Double precioMaximo) {
        return librosRepository.findByPrecioBetween(precioMinimo, precioMaximo)
                .stream()
                .map(libroMapper::toDto)
                .toList();
    }

    @Override
    public LibroDto alta(LibroDto libroDto) {
        if (librosRepository.existsById(libroDto.isbn())) {
            throw new LibroExistsException(libroDto.isbn());
        }
        LibroEntity libroEntity = libroMapper.toEntity(libroDto);
        return libroMapper.toDto(librosRepository.save(libroEntity));
    }

    @Override
    public LibroDto eliminarPorIsbn(Long isbn) {
        return librosRepository.findById(isbn)
                .map(libroEntity -> {
                    librosRepository.deleteById(isbn);
                    return libroMapper.toDto(libroEntity);
                })
                .orElse(null);
    }
}

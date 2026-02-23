package com.Note.service;

import com.Note.exception.BadRequestException;
import com.Note.exception.NotFoundException;
import com.Note.model.Tag;
import com.Note.repository.ITagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class TagService implements ITagService{

    @Autowired
    private ITagRepository repositorio;


    @Override
    public Tag crearTag(Tag tag) {
        if (tag.getNombre() == null || tag.getNombre().equals("")) {
            throw new BadRequestException("El nombre del tag no puede estar vacio.");
        }
        if (repositorio.findByNombreIgnoreCase(tag.getNombre()).isPresent()) {
            throw new BadRequestException("Ya existe un tag con este nombre.");
        }
        return repositorio.save(tag);
    }

    @Override
    public List<Tag> listarTags() {
        return repositorio.findAll();
    }

    @Override
    public Tag buscarTagPorId(Long id) {
        return repositorio.findById(id).orElseThrow(()->new NotFoundException("No se encontró un tag con ese ID"));
    }

    @Override
    public void eliminarTag(Long id) {
        Tag tag = buscarTagPorId(id);
        repositorio.delete(tag);
    }
}

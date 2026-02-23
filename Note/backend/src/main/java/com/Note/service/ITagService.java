package com.Note.service;

import com.Note.model.Tag;
import java.util.List;

public interface ITagService {

    public Tag crearTag(Tag tag);

    List<Tag> listarTags();

    Tag buscarTagPorId(Long id);

    void eliminarTag(Long id);
}


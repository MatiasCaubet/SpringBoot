package com.Note.service;

import com.Note.exception.NotFoundException;
import com.Note.model.Nota;
import com.Note.model.Tag;
import com.Note.repository.INotaRepository;
import com.Note.repository.ITagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NotaService implements INotaService{

    @Autowired
    private INotaRepository repositorio;

    @Autowired
    private ITagRepository repositorioTag;


    @Override
    public Nota crearNota(Nota nota) {
        return repositorio.save(nota);
    }

    @Override
    public List<Nota> listarNotas() {
        return repositorio.findAll();
    }

    @Override
    public List<Nota> listarNotasActivas() {
        return repositorio.findByArchivada(false);
    }

    @Override
    public List<Nota> listarNotasArchivadas() {
        return repositorio.findByArchivada(true);
    }

    @Override
    public Nota buscarNotaPorId(Long id) {
        return repositorio.findById(id).orElseThrow(()->new NotFoundException("No se encontro el nota con el id: "+id));
    }

    @Override
    public Nota editarNota(Long id, Nota nota) {
        Nota notaExistente = buscarNotaPorId(id);
        notaExistente.setTitulo(nota.getTitulo());
        notaExistente.setContenido(nota.getContenido());
        notaExistente.setTags(nota.getTags());

        return repositorio.save(notaExistente);
    }

    @Override
    public void eliminarNota(Long id) {
    Nota nota = buscarNotaPorId(id);
    repositorio.delete(nota);
    }

    @Override
    public Nota archivarNota(Long id) {
        Nota nota = buscarNotaPorId(id);
        if (nota.getArchivada()==false) nota.setArchivada(true);
        return repositorio.save(nota);
    }

    @Override
    public Nota desarchivarNota(Long id) {
        Nota nota = buscarNotaPorId(id);
        if (nota.getArchivada()==true) nota.setArchivada(false);

        return repositorio.save(nota);
    }


    private Tag buscarTagPorId(Long id) {
        return repositorioTag.findById(id).orElseThrow(()-> new NotFoundException("El tag buscado no existe"));
    }

    @Override
    public Nota quitarTagDeNota(Long id, Long idTag) {
        Nota nota = this.buscarNotaPorId(id);
        Tag tag= this.buscarTagPorId(idTag);

        nota.getTags().removeIf(tagId -> tagId.getId().equals(tag.getId()));

        return repositorio.save(nota);

    }

    @Override
    public Nota agregarTagANota(Long id, Long idTag) {
        Nota nota = this.buscarNotaPorId(id);
        Tag tag= this.buscarTagPorId(idTag);

        boolean yaExiste = nota.getTags().stream()
                .anyMatch(t -> t.getId().equals(idTag));

        if (!yaExiste) nota.getTags().add(tag);

        return repositorio.save(nota);

    }

    @Override
    public List<Nota> filtrarNotasPorTag(String tag, Boolean archivada) {

        if (archivada==null) return repositorio.findByTagsNombreIgnoreCase(tag);

        return repositorio.findByTagsNombreIgnoreCaseAndArchivada(tag, archivada);

    }


}

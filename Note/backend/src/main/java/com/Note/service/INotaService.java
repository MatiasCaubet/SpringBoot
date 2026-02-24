package com.Note.service;
import com.Note.model.Nota;
import java.util.List;
public interface INotaService
{

    Nota crearNota(Nota nota);

    List<Nota> listarNotas();

    List<Nota> listarNotasActivas();

    List<Nota> listarNotasArchivadas();

    Nota buscarNotaPorId(Long id);

    Nota editarNota(Long id, Nota nota);

    void eliminarNota(Long id);

    Nota archivarNota(Long id);

    Nota desarchivarNota(Long id);

    Nota quitarTagDeNota(Long id, Long idTag);

    Nota agregarTagANota (Long id, Long idTag);

    List <Nota> filtrarNotasPorTag (String tag, Boolean archivada);


}

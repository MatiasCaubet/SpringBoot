package com.Note.repository;

import com.Note.model.Nota;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface INotaRepository extends JpaRepository<Nota, Long> {


    List<Nota> findByArchivada(Boolean archivada);

    List<Nota> findByTagsNombreIgnoreCase(String nombreTag);

    List<Nota> findByTagsNombreIgnoreCaseAndArchivada(String nombreTag, Boolean archivada);
}

package com.Note.repository;

import com.Note.model.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ITagRepository extends JpaRepository<Tag, Long> {

    Optional<Tag> findByNombreIgnoreCase(String nombre);

}

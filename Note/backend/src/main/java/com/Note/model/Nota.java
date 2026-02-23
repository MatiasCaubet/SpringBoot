package com.Note.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;


@Entity
@Getter@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Nota {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String contenido;
    private Boolean archivada=false;
    private LocalDate fechaCreacion;
    private LocalDate fechaModificacion;
    @ManyToMany
    @JoinTable(
            name = "nota_tag",
            joinColumns = @JoinColumn(name = "nota_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    private List<Tag> tags= new LinkedList<>();






}

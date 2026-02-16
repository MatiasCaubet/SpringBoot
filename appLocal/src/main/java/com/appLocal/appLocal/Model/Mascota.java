package com.appLocal.appLocal.Model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter@Setter
public class Mascota {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    Long id_mascota;
    String nombreMascota;
    String especie;
    String raza;
    String color;


    public Mascota() {
    }

    public Mascota(Long idMascota, String nombreMascota, String especie, String Raza, String color) {
        this.id_mascota = idMascota;
        this.nombreMascota = nombreMascota;
        this.especie = especie;
        this.raza = Raza;
        this.color = color;
    }



}

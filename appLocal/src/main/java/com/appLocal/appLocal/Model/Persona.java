package com.appLocal.appLocal.Model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter @Setter
public class Persona {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private long id;
    private String nombre;
    private String apellido;
    private int edad;
    @OneToOne
    @JoinColumn(name="mascota_id_mascota", referencedColumnName = "id_mascota")
    private Mascota mascota;

    public Persona(String nombre, String apellido, int edad, Mascota mascota) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.mascota = mascota;
    }

    public Persona() {}


}

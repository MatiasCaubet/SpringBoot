package com.pruebaLocal.demo.dominio;


import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Cliente {
    private String nombre;
    private String apellido;
    private int edad;

    public Cliente(String nombre, String apellido, int edad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
    }

    @Override
    public String toString(){
        return nombre + " " + apellido + " " + edad;
    }


}

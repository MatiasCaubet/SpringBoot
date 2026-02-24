package com.pruebaLocal.demo.dominio;

import org.springframework.jndi.JndiObjectTargetSource;
import org.springframework.stereotype.Service;

@Service
public class Notas implements INotas {




    public Notas(){

    }

    public double calcularPromedio(Integer nota1, Integer nota2, Integer nota3){
        return (nota1 + nota2 + nota3) / 3;
    }
}

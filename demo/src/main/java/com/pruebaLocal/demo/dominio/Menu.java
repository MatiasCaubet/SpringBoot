package com.pruebaLocal.demo.dominio;
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

@Getter@Setter
public class Menu {
    private List<Plato> platos;


    public Menu(){
        this.platos = new ArrayList<>();
    }


    public void agregarPlato (Plato plato){
        platos.add(plato);

    }

    public Plato traerPlato (Integer id){
        return this.platos.stream().filter(plato -> plato.getId()==id).findFirst().orElse(null);
    }
}

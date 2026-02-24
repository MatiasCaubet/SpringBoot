package com.pruebaLocal.demo.Controlador;
import ch.qos.logback.core.net.SyslogOutputStream;
import ch.qos.logback.core.net.server.Client;
import com.pruebaLocal.demo.dominio.*;
import com.pruebaLocal.demo.dominio.Menu;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.print.DocFlavor;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;


@RestController
public class Controller {



    @GetMapping("/{nombre}")
    public String hello(@PathVariable String nombre){
        return "Hi "+nombre;
    }

    @GetMapping ("/hola")
    public String hello2(@RequestParam String nombre, @RequestParam String apellido, @RequestParam int edad){
        return "Hi "+nombre+" "+apellido+", tu edad es "+edad+" años";
    }

    @GetMapping("/chau2")
        public String bye(){
            return "bye Bob";
        }

    @GetMapping("/suma/{num1}/{num2}")
    public int suma(@PathVariable int num1,@PathVariable int num2){
        return num1+num2;
    }

    @GetMapping("/calculadora/{num}")
    public String calcular(@PathVariable int num){
        return "La cantidad en litros es: "+ num* 3.754_1;
    }


    @PostMapping("/cliente")
    public void cliente(@RequestBody Cliente cliente){
        System.out.println(cliente.toString());
    }

    @GetMapping ("/clientes")
    @ResponseBody
    public List<Cliente> clientes(){
        List<Cliente> clientes = new ArrayList<>();
        clientes.add(new Cliente("Matias", "Caubet", 34));
        clientes.add(new Cliente("Luiz", "Caubet", 35));
        clientes.add(new Cliente("Luiz", "Gonzalez", 30));
        return clientes;
    }


    @GetMapping("/platos/{id}")
    @ResponseBody
        public Plato traerPlato (@PathVariable  Integer id){
            Plato plato = new Plato(1, "Empanada", 30, "empanadita");
            Plato plato2 = new Plato(2, "Pizza", 30, "Fugazzetta");
            Plato plato3 = new Plato(3, "Asado", 100, "Pizza");
            int valor = Integer.valueOf(id);
            Menu menu = new Menu();
            menu.agregarPlato(plato);
            menu.agregarPlato(plato2);
            menu.agregarPlato(plato3);
            return menu.traerPlato(id);

        }


    @Autowired
    INotas notas;
   @GetMapping("/notas")
   public double Calcularnotas(@RequestParam Integer nota1,@RequestParam Integer nota2, @RequestParam Integer nota3){
      return notas.calcularPromedio(nota1, nota2, nota3);
   }

    }



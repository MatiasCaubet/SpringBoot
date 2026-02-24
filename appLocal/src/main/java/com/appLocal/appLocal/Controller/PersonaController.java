package com.appLocal.appLocal.Controller;


import com.appLocal.appLocal.Model.Persona;
import com.appLocal.appLocal.Service.IPersonaService;
import com.appLocal.appLocal.Service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PersonaController {

    @Autowired
    private IPersonaService personaService;

        @GetMapping ("/personas/traer")
            public List<Persona> getPersonas(){
            return personaService.getPersonas();
        }
        @PostMapping("/personas/crear")
        public String crearPersona(@RequestBody Persona persona){
            personaService.savePersona(persona);
            return "La persona fue creada correctamente";
        }

        @DeleteMapping("/personas/borrar/{id}")
        public String borrarPersona(@PathVariable Long id){
            personaService.deletePersona(id);
            return "La persona fue borrada correctamente";
        }

        @PutMapping("/personas/editar/{id_modificar}")
        public Persona editarPersona(@PathVariable Long id_modificar,
                                    @RequestParam(required = false, name= "nombre") String nuevoNombre,
                                    @RequestParam(required = false, name="apellido") String nuevoApellido,
                                    @RequestParam(required = false, name="edad") Integer nuevaEdad){
            personaService.editarPersona(id_modificar, nuevoNombre, nuevoApellido, nuevaEdad);

            Persona persona = personaService.findPersona(id_modificar);

            return  persona;


        }

        @PutMapping("/personas/editar")
    public Persona editarPersona(@RequestBody Persona persona){
            personaService.editarPersona(persona);

            return personaService.findPersona(persona.getId());

        }


    }




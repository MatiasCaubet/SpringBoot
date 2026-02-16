package com.appLocal.appLocal.Controller;


import com.appLocal.appLocal.Model.Mascota;
import com.appLocal.appLocal.Service.MascotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MascotaController {

    @Autowired
    private MascotaService mascotaService;

    @GetMapping("/mascotas/traer")
    public List<Mascota> traerMascotas() {
        return mascotaService.getMascotas();
    }

    @PostMapping("/mascotas/crear")
    public String crearMascota(@RequestBody Mascota mascota) {
        mascotaService.saveMascota(mascota);
        return "La mascota fue creada correctamente";
    }

    @DeleteMapping("/mascotas/borrar/{id_borrar}")
    public String borrarMascota(@RequestParam long id_borrar) {
        mascotaService.deleteMascota(id_borrar);
        return "La mascota fue borrada correctamente";
    }

    @PutMapping("/mascotas/editar/{id_modificar}")
    public Mascota editarMascota (@PathVariable long id_modificar,
                                  @RequestParam(required = false, name = "nombre") String nuevoNombre,
                                  @RequestParam(required = false, name= "especie") String nuevaEspecie,
                                  @RequestParam(required = false, name= "raza") String nuevaRaza,
                                  @RequestParam(required = false, name= "color") String nuevoColor){
        mascotaService.editarMascota(id_modificar, nuevoNombre, nuevaEspecie, nuevaRaza, nuevoColor);

        Mascota mascota = mascotaService.findMascota(id_modificar);
        return mascota;
    }


}

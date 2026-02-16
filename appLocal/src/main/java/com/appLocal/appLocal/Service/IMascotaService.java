package com.appLocal.appLocal.Service;

import com.appLocal.appLocal.Model.Mascota;
import com.appLocal.appLocal.Model.Persona;

import java.util.List;

public interface IMascotaService {


    public List<Mascota> getMascotas();

    public void saveMascota(Mascota mascota);

    public void deleteMascota(Long id);

    public Mascota findMascota(Long id);

    public void editarMascota(Long idOriginal, String nuevoNombre, String nuevaEspecie, String nuevaRaza, String nuevoColor);


}

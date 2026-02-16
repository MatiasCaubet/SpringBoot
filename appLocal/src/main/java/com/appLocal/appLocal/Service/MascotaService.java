package com.appLocal.appLocal.Service;


import com.appLocal.appLocal.Model.Mascota;
import com.appLocal.appLocal.Repository.IMascotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MascotaService implements IMascotaService{
    @Autowired
    private IMascotaRepository mascotaRepository;



    @Override
    public List<Mascota> getMascotas() {
        return mascotaRepository.findAll();
    }

    @Override
    public void saveMascota(Mascota mascota) {
        mascotaRepository.save(mascota);
    }

    @Override
    public void deleteMascota(Long id) {
        mascotaRepository.deleteById(id);
    }

    @Override
    public Mascota findMascota(Long id) {
        return mascotaRepository.findById(id).orElse(null);
    }

    public void editarMascota(Long idOriginal, String nuevoNombre, String nuevaEspecie, String nuevaRaza, String nuevoColor) {
        Mascota mascotaTemp = this.findMascota(idOriginal);
        mascotaTemp.setNombreMascota(nuevoNombre);
        mascotaTemp.setEspecie(nuevaEspecie);
        mascotaTemp.setRaza(nuevaRaza);
        mascotaTemp.setColor(nuevoColor);


        this.saveMascota(mascotaTemp);
    }



}

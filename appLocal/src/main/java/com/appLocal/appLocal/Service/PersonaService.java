package com.appLocal.appLocal.Service;

import com.appLocal.appLocal.Model.Persona;
import com.appLocal.appLocal.Repository.IPersonaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class PersonaService implements IPersonaService {
    @Autowired
    private IPersonaRepository personaRepository;


    @Override
    public List<Persona> getPersonas() {
        return personaRepository.findAll();
    }

    @Override
    public void savePersona(Persona persona) {
        personaRepository.save(persona);
    }

    @Override
    public void deletePersona(Long id) {
        personaRepository.deleteById(id);
    }

    @Override
    public Persona findPersona(Long id) {
        return personaRepository.findById(id).orElse(null);
    }

    public void editarPersona(Long idOriginal, String nuevoNombre, String nuevoApellido, int nuevaEdad) {
        Persona personaTemp = this.findPersona(idOriginal);
        personaTemp.setNombre(nuevoNombre);
        personaTemp.setApellido(nuevoApellido);
        personaTemp.setEdad(nuevaEdad);


        this.savePersona(personaTemp);
    }


    public void editarPersona(Persona persona){
            this.personaRepository.save(persona);
    }
}

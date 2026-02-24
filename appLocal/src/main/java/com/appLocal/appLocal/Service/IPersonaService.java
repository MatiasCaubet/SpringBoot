package com.appLocal.appLocal.Service;

import com.appLocal.appLocal.Model.Persona;

import java.util.List;

public interface IPersonaService {

    public List<Persona> getPersonas();

    public void savePersona(Persona persona);

    public void deletePersona(Long id);

    public Persona findPersona(Long id);

    public void editarPersona(Long idOriginal, String nuevoNombre, String nuevoApellido, int nuevaEdad);

    void editarPersona(Persona persona);
}

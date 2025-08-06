package org.uce.repository;

import java.util.List;

import org.uce.repository.models.Estudiante;

public interface IEstudianteRepo {

    void save(Estudiante estudiante);

    List<Estudiante> findAll();

    Estudiante findByCedulEstudiante(String cedula);

}

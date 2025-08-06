package org.uce.services;

import java.util.List;

import org.uce.services.dto.EstudianteDTO;
import org.uce.services.dto.EstudianteDTORespose;

public interface IEstudianteService {

    void save(EstudianteDTO estudianteDTO);

    // listar estudiantes pero solo con dos atributos cedula y nombre
    List<EstudianteDTORespose> findAll();

    // buscar estudiante por cedula, estudiante completo no solo cedula y nombre
    EstudianteDTO findByCedulaEstudiante(String cedula);

}

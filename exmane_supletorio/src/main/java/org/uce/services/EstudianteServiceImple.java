package org.uce.services;

import java.util.List;
import java.util.stream.Collectors;

import org.uce.repository.IEstudianteRepo;
import org.uce.repository.models.Estudiante;
import org.uce.services.dto.EstudianteDTO;
import org.uce.services.dto.EstudianteDTORespose;
import org.uce.services.mapper.EstudianteMapper;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EstudianteServiceImple implements IEstudianteService {

    @Inject
    IEstudianteRepo estudianteRepo;

    @Override
    public void save(EstudianteDTO estudianteDTO) {
        Estudiante estudiante = EstudianteMapper.toEntity(estudianteDTO);
        estudianteRepo.save(estudiante);
    }

    @Override
    public List<EstudianteDTORespose> findAll() {
        List<Estudiante> estudiantes = estudianteRepo.findAll();
        List<EstudianteDTORespose> responseList = estudiantes.stream()
                .map(estudiante -> {
                    EstudianteDTORespose response = new EstudianteDTORespose();
                    response.setCedula(estudiante.getCedula());
                    response.setNombre(estudiante.getNombre());
                    return response;
                })
                .collect(Collectors.toList());
        return responseList;
    }

    @Override
    public EstudianteDTO findByCedulaEstudiante(String cedula) {
        Estudiante estudiante = estudianteRepo.findByCedulEstudiante(cedula);
        return EstudianteMapper.toDTO(estudiante);
    }

}

package org.uce.services.mapper;

import org.uce.repository.models.Estudiante;
import org.uce.services.dto.EstudianteDTO;

public class EstudianteMapper {
    public static EstudianteDTO toDTO(Estudiante estudiante) {

        EstudianteDTO dto = new EstudianteDTO();
        dto.setId(estudiante.getId());
        dto.setNombre(estudiante.getNombre());
        dto.setApellido(estudiante.getApellido());
        dto.setCedula(estudiante.getCedula());
        dto.setFechaNacimiento(estudiante.getFechaNacimiento());
        dto.setGenero(estudiante.getGenero());
        return dto;
    }

    public static Estudiante toEntity(EstudianteDTO dto) {
        if (dto == null) {
            return null;
        }

        Estudiante estudiante = new Estudiante();
        estudiante.setId(dto.getId());
        estudiante.setNombre(dto.getNombre());
        estudiante.setApellido(dto.getApellido());
        estudiante.setCedula(dto.getCedula());
        estudiante.setFechaNacimiento(dto.getFechaNacimiento());
        estudiante.setGenero(dto.getGenero());
        return estudiante;
    }

}

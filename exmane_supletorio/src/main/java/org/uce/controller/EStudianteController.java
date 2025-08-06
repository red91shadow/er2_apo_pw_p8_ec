package org.uce.controller;

import org.uce.services.IEstudianteService;
import org.uce.services.dto.EstudianteDTO;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/estudiante")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EStudianteController {

    @Inject
    IEstudianteService estudianteService;

    @GET
    public Response getEstudiantes() {

        return Response.ok().entity(estudianteService.findAll()).build();
    }

    @POST
    public Response createEstudiante(EstudianteDTO estudiante) {
        estudianteService.save(estudiante);
        return Response.status(Response.Status.CREATED).entity(estudiante).build();
    }

    @GET
    @Path("/{cedula}")
    public Response getEstudianteByCedula(@PathParam("cedula") String cedula) {
        EstudianteDTO estudiante = estudianteService.findByCedulaEstudiante(cedula);
        if (estudiante == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok().entity(estudiante).build();
    }

}
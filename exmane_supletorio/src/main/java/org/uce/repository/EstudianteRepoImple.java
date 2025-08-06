package org.uce.repository;

import java.util.List;

import org.uce.repository.models.Estudiante;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class EstudianteRepoImple implements IEstudianteRepo {
    @Inject
    EntityManager entityManager;

    @Override
    public void save(Estudiante estudiante) {
        this.entityManager.persist(estudiante);
    }

    @Override
    public List<Estudiante> findAll() {
        return this.entityManager.createQuery("SELECT e FROM Estudiante e", Estudiante.class).getResultList();
    }

    @Override
    public Estudiante findByCedulEstudiante(String cedula) {
        return this.entityManager.createQuery("SELECT e FROM Estudiante e WHERE e.cedula = :cedula", Estudiante.class)
                .setParameter("cedula", cedula)
                .getSingleResult();
    }

}

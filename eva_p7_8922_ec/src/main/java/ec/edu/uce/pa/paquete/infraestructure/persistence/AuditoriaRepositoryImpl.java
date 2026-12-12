package ec.edu.uce.pa.paquete.infraestructure.persistence;

import ec.edu.uce.pa.paquete.domain.model.Auditoria;
import ec.edu.uce.pa.paquete.domain.model.Vehiculo;
import ec.edu.uce.pa.paquete.domain.repository.AuditoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AuditoriaRepositoryImpl implements AuditoriaRepository {
    @Inject
    EntityManager entityManager;

    @Override
    public void insert(Auditoria auditoria) {
        this.entityManager.persist(auditoria);
    }

}

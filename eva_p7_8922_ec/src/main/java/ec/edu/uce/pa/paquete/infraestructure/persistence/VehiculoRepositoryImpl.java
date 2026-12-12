package ec.edu.uce.pa.paquete.infraestructure.persistence;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.domain.model.Vehiculo;
import ec.edu.uce.pa.paquete.domain.repository.VehiculoRepository;
import ec.edu.uce.pa.paquete.infraestructure.interceptor.AuditarOperacion;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class VehiculoRepositoryImpl implements VehiculoRepository {
    @Inject
    EntityManager entityManager;

    @AuditarOperacion
    @Override
    public void insert(Vehiculo vehiculo) {
        this.entityManager.persist(vehiculo);
    }

    @AuditarOperacion
    @Override
    public void delete(Vehiculo vehiculo) {
        Vehiculo entidad = this.entityManager.merge(vehiculo);
        this.entityManager.remove(entidad);
    }

    @AuditarOperacion
    @Override
    public void update(Vehiculo vehiculo) {
        this.entityManager.merge(vehiculo);
    }

    @AuditarOperacion
    @Override
    public Optional<Vehiculo> read(Integer id) {
        Vehiculo vehiculo = this.entityManager.find(Vehiculo.class, id);
        return Optional.ofNullable(vehiculo);
    }

    @Override
    public List<Vehiculo> readByPlaca(String placa) {
        TypedQuery<Vehiculo> query = this.entityManager
                .createQuery("SELECT a FROM Vehiculo a WHERE a.placa = :placaParametro", Vehiculo.class);
        query.setParameter("placaParametro", placa);
        return query.getResultList();
    }

    @Override
    public List<Vehiculo> readBySuperiorPrice(Double precio) {
        Query query = this.entityManager
                .createNativeQuery("SELECT * FROM vehiculos WHERE vehi_precio > :precioParametro  ", Vehiculo.class);
        query.setParameter("precioParametro", precio);
        return query.getResultList();
    }

}

package ec.edu.uce.pa.paquete.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.domain.model.Vehiculo;
import ec.edu.uce.pa.paquete.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoService {
    @Inject
    VehiculoRepository vehiculoRepository;

    public void crear(Vehiculo vehiculo) {
        this.vehiculoRepository.insert(vehiculo);
    }

    public void borrar(Vehiculo vehiculo) {
        this.vehiculoRepository.delete(vehiculo);
    }

    public void actualizar(Vehiculo vehiculo) {
        this.vehiculoRepository.update(vehiculo);
    }

    public Optional<Vehiculo> buscarPorId(Integer id) {
        return this.vehiculoRepository.read(id);
    }

    public List<Vehiculo> buscarPorPlaca(String placa) {
        return this.vehiculoRepository.readByPlaca(placa);
    }

    public List<Vehiculo> buscarPorPrecioSuperior(Double precio) {
        return this.vehiculoRepository.readBySuperiorPrice(precio);

    }

}

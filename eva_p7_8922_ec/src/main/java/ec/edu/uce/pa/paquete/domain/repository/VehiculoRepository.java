package ec.edu.uce.pa.paquete.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.domain.model.Vehiculo;

public interface VehiculoRepository {
    public void insert(Vehiculo vehiculo);

    public void delete(Vehiculo vehiculo);

    public void update(Vehiculo vehiculo);

    public Optional<Vehiculo> read(Integer id);

    public List<Vehiculo> readByPlaca(String placa);

    public List<Vehiculo> readBySuperiorPrice(Double precio);
}

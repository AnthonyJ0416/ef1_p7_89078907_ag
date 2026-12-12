package ec.edu.uce.pa.paquete;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.application.VehiculoService;
import ec.edu.uce.pa.paquete.domain.model.Vehiculo;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {
    @Inject
    VehiculoService vehiculoService;

    @Override
    public int run(String... args) throws Exception {
        System.out.println("hello quarkus");
        Vehiculo v1 = new Vehiculo();
        v1.setPlaca("PAA4742");
        v1.setMarca("LADA");
        v1.setPrecio(5000.0);
        v1.setAnioFabricacion("2006");
        v1.setFechaRegistro(LocalDateTime.now());

        Vehiculo v2 = new Vehiculo();
        v2.setPlaca("PEE6566");
        v2.setMarca("Chevrolet");
        v2.setPrecio(10000.0);
        v2.setAnioFabricacion("2020");
        v2.setFechaRegistro(LocalDateTime.now());

        // inserts
        System.out.println("Insertando Vehiculos:");
        System.out.println(v1);
        System.out.println(v2);
        this.vehiculoService.crear(v1);
        this.vehiculoService.crear(v2);

        // BUSQUEDA JPQL
        List<Vehiculo> vehiculosPorPlaca = this.vehiculoService.buscarPorPlaca("PAA4742");
        System.out.println("BUSQUEDA EXISTENTE - vehiculo con placa PAA4742 ");
        System.out.println(vehiculosPorPlaca);

        List<Vehiculo> vehiculosPorPlacaInexistente = this.vehiculoService.buscarPorPlaca("000000");
        System.out.println("BUSQUEDA EXISTENTE - vehiculo con placa inexistente ");
        

        // BUSQUEDA NATIVE

        List<Vehiculo> vehiculosPorPrecio = this.vehiculoService.buscarPorPrecioSuperior(5001.0);
        System.out.println("BUSQUEDA por precio mayor a 5001 ");
        System.out.println(vehiculosPorPrecio);

        // AUDITORIA
        // update
        v1.setPrecio(1000000.0);
        this.vehiculoService.actualizar(v1);
        System.out.println("Vehiculo actualziado:" + v1);

        // read
        Optional<Vehiculo> vehiculoEncontrado = this.vehiculoService.buscarPorId(1);
         System.out.println("Vehiculo encontrado:" + vehiculoEncontrado);

        // delete
         System.out.println("Borrando vehiculo:" + v1);
        this.vehiculoService.borrar(v1);
       

        return 0;
    }

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

}

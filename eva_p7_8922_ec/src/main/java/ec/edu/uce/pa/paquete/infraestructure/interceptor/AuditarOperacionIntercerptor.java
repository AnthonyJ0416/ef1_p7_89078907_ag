package ec.edu.uce.pa.paquete.infraestructure.interceptor;

import java.time.LocalDateTime;

import ec.edu.uce.pa.paquete.domain.model.Auditoria;
import ec.edu.uce.pa.paquete.domain.repository.AuditoriaRepository;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@AuditarOperacion
@Interceptor
public class AuditarOperacionIntercerptor {
    @Inject
    private AuditoriaRepository auditoriaRepository;

    @AroundInvoke
    public Object interceptar(InvocationContext context) throws Exception {
        LocalDateTime fechaEjecucion = LocalDateTime.now();

        String nombreMetodo = context.getMethod().getName();
        Long tiempoInicio = System.currentTimeMillis();
        Object resultado = context.proceed();
        Long tiempoFin = System.currentTimeMillis();
        Long tiempoEjecucion = tiempoFin - tiempoInicio;

        System.out.println("[AUDITORIA] interceptando metodo:" + nombreMetodo);
        System.out.println("Fecha de ejecucion:" + fechaEjecucion);
        System.out.println("Tiempo ejecucion:" + tiempoEjecucion + " ms");

        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo(nombreMetodo);
        auditoria.setFechaHoraEjecucion(fechaEjecucion);
        auditoria.setTiempoEjecucion(tiempoEjecucion);

        this.auditoriaRepository.insert(auditoria);

        return resultado;
    }

}

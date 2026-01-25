package ms_pacientes.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "msv-citas")
public interface CitaClient {

    @GetMapping("/validar-eliminacion-paciente/{id}")
    Boolean puedeEliminarPaciente(@PathVariable Long id);
}

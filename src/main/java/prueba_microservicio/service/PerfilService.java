package prueba_microservicio.service;

import prueba_microservicio.dto.PerfilResponse;
import prueba_microservicio.dto.TransaccionRequest;
import prueba_microservicio.dto.TransaccionResponse;

public interface PerfilService {
    PerfilResponse obtenerPerfil(String idCliente);
    TransaccionResponse registrarTransaccion(String idCliente, TransaccionRequest req);
}

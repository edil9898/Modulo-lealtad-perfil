package prueba_microservicio.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import prueba_microservicio.dto.TipoOperacion;
import prueba_microservicio.model.TransaccionEntity;

import java.util.Optional;
import java.util.UUID;

public interface TransaccionRepository extends JpaRepository<TransaccionEntity, UUID> {
    Optional<TransaccionEntity> findByIdClienteAndTipoAndReferencia(String idCliente, TipoOperacion tipo, String referencia);
}


package prueba_microservicio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import prueba_microservicio.model.PerfilEntity;

public interface PerfilRepository extends JpaRepository<PerfilEntity, String> {}


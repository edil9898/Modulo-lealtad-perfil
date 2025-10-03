package prueba_microservicio.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.OffsetDateTime;

@Entity
@Table(name = "perfiles")
@Getter @Setter @ToString
public class PerfilEntity {

    @Id
    @Column(name = "id_cliente", nullable = false, length = 64)
    private String idCliente;                 // PK simple = idCliente

    @Column(nullable = false)
    private int saldoPuntos = 0;

    @Column(nullable = false)
    private int puntosBloqueados = 0;

    @Column(nullable = false)
    private OffsetDateTime ultimaActualizacion = OffsetDateTime.now();
}

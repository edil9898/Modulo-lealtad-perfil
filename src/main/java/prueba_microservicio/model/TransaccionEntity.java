package prueba_microservicio.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import prueba_microservicio.dto.TipoOperacion;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "transacciones",
        uniqueConstraints = @UniqueConstraint(name = "uk_cliente_tipo_ref",
                columnNames = {"id_cliente", "tipo", "referencia"}))
@Getter @Setter @ToString
public class TransaccionEntity {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "id_cliente", nullable = false, length = 64)
    private String idCliente;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoOperacion tipo;

    @Column(nullable = false)
    private int puntos;                       // siempre positivo

    @Column(nullable = false, length = 120)
    private String referencia;                // idFactura / idCanje

    @Column(length = 255)
    private String motivo;

    @Column(nullable = false)
    private OffsetDateTime fecha = OffsetDateTime.now();
}


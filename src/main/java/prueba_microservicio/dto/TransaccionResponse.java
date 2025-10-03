package prueba_microservicio.dto;

import java.time.OffsetDateTime;

public record TransaccionResponse(
        String idTransaccion,
        String idCliente,
        int nuevoSaldo,
        int puntosBloqueados,
        TipoOperacion tipo,
        String referencia,
        OffsetDateTime fecha
) {}


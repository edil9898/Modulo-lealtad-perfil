package prueba_microservicio.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TransaccionRequest(
        @NotNull TipoOperacion tipo,
        @Min(1) int puntos,            // positivo
        @NotBlank String referencia,   // idFactura / idCanje
        String motivo
) {}


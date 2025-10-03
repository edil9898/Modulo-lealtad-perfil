package prueba_microservicio.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import prueba_microservicio.dto.PerfilResponse;
import prueba_microservicio.dto.TransaccionRequest;
import prueba_microservicio.dto.TransaccionResponse;
import prueba_microservicio.service.PerfilService;

@RestController
@RequestMapping("/v1/perfiles")
@RequiredArgsConstructor
public class PerfilController {

    private final PerfilService service;

    @GetMapping("/{idCliente}")
    public ResponseEntity<PerfilResponse> get(@PathVariable String idCliente) {
        return ResponseEntity.ok(service.obtenerPerfil(idCliente));
    }

    @PostMapping("/{idCliente}/transacciones")
    public ResponseEntity<TransaccionResponse> tx(
            @PathVariable String idCliente,
            @Valid @RequestBody TransaccionRequest req
    ) {
        var resp = service.registrarTransaccion(idCliente, req);
        return ResponseEntity.status(HttpStatus.CREATED).body(resp);
    }
}

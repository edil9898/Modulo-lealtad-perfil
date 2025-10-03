package prueba_microservicio.dto;

public enum TipoOperacion {
    ACUMULACION,  // sumar al saldo
    BLOQUEO,      // mover del saldo a bloqueados
    DESBLOQUEO,   // devolver de bloqueados al saldo
    CANJE         // consumir bloqueados
}

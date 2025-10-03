package prueba_microservicio.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import prueba_microservicio.dto.PerfilResponse;
import prueba_microservicio.dto.TransaccionRequest;
import prueba_microservicio.dto.TransaccionResponse;
import prueba_microservicio.model.PerfilEntity;
import prueba_microservicio.model.TransaccionEntity;
import prueba_microservicio.repository.PerfilRepository;
import prueba_microservicio.repository.TransaccionRepository;
import prueba_microservicio.service.PerfilService;

import java.time.OffsetDateTime;

@Service
@RequiredArgsConstructor
public class PerfilServiceImpl implements PerfilService {

    private final PerfilRepository perfilRepo;
    private final TransaccionRepository txRepo;

    @Override
    public PerfilResponse obtenerPerfil(String idCliente) {
        var perfil = perfilRepo.findById(idCliente)
                .orElseGet(() -> {
                    var p = new PerfilEntity();
                    p.setIdCliente(idCliente);
                    p.setUltimaActualizacion(OffsetDateTime.now());
                    return perfilRepo.save(p);
                });
        return new PerfilResponse(perfil.getIdCliente(), perfil.getSaldoPuntos(),
                perfil.getPuntosBloqueados(), perfil.getUltimaActualizacion());
    }

    @Override
    @Transactional
    public TransaccionResponse registrarTransaccion(String idCliente, TransaccionRequest req) {
        var ya = txRepo.findByIdClienteAndTipoAndReferencia(idCliente, req.tipo(), req.referencia());
        if (ya.isPresent()) {
            var t = ya.get();
            var p = perfilRepo.findById(idCliente).orElseThrow();
            return new TransaccionResponse(t.getId().toString(), idCliente,
                    p.getSaldoPuntos(), p.getPuntosBloqueados(), t.getTipo(), t.getReferencia(), t.getFecha());
        }
        var perfil = perfilRepo.findById(idCliente).orElseGet(() -> {
            var p = new PerfilEntity(); p.setIdCliente(idCliente); return perfilRepo.save(p);
        });
        switch (req.tipo()) {
            case ACUMULACION -> perfil.setSaldoPuntos(perfil.getSaldoPuntos() + req.puntos());
            case BLOQUEO -> { if (perfil.getSaldoPuntos() < req.puntos()) throw new IllegalStateException("Puntos insuficientes");
                perfil.setSaldoPuntos(perfil.getSaldoPuntos() - req.puntos());
                perfil.setPuntosBloqueados(perfil.getPuntosBloqueados() + req.puntos()); }
            case DESBLOQUEO -> { if (perfil.getPuntosBloqueados() < req.puntos()) throw new IllegalStateException("No hay bloqueados suficientes");
                perfil.setPuntosBloqueados(perfil.getPuntosBloqueados() - req.puntos());
                perfil.setSaldoPuntos(perfil.getSaldoPuntos() + req.puntos()); }
            case CANJE -> { if (perfil.getPuntosBloqueados() < req.puntos()) throw new IllegalStateException("No hay bloqueados suficientes para canjear");
                perfil.setPuntosBloqueados(perfil.getPuntosBloqueados() - req.puntos()); }
        }
        perfil.setUltimaActualizacion(OffsetDateTime.now());
        perfilRepo.save(perfil);

        var tx = new TransaccionEntity();
        tx.setIdCliente(idCliente); tx.setTipo(req.tipo()); tx.setPuntos(req.puntos());
        tx.setReferencia(req.referencia()); tx.setMotivo(req.motivo());
        try { txRepo.save(tx); } catch (DataIntegrityViolationException e) {
            var t = txRepo.findByIdClienteAndTipoAndReferencia(idCliente, req.tipo(), req.referencia()).orElseThrow();
            return new TransaccionResponse(t.getId().toString(), idCliente,
                    perfil.getSaldoPuntos(), perfil.getPuntosBloqueados(), t.getTipo(), t.getReferencia(), t.getFecha());
        }
        return new TransaccionResponse(tx.getId().toString(), idCliente,
                perfil.getSaldoPuntos(), perfil.getPuntosBloqueados(), tx.getTipo(), tx.getReferencia(), tx.getFecha());
    }
}

package com.api.apireservas.service;

import com.api.apireservas.dto.CrearReservaDTO;
import com.api.apireservas.model.EstadoReserva;
import com.api.apireservas.model.Reserva;
import com.api.apireservas.model.Rol;
import com.api.apireservas.model.Usuario;
import com.api.apireservas.repository.ReservaRepository;
import com.api.apireservas.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservaService {
    private final ReservaRepository reservaRepo;
    private final UsuarioRepository usuarioRepo;

    public ReservaService(ReservaRepository reservaRepo, UsuarioRepository usuarioRepo) {
        this.reservaRepo = reservaRepo;
        this.usuarioRepo = usuarioRepo;
    }

    //Crear reserva
    public Reserva crear(CrearReservaDTO dto) {
        Usuario usuario = usuarioRepo.findById(dto.getUsuarioId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        if(usuario.getRol() != Rol.CLIENTE){
            throw new RuntimeException("Usuario no encontrado");
        }

        Reserva reserva = new  Reserva();
        reserva.setFecha(dto.getFecha());
        reserva.setHora( dto.getHora() );
        reserva.setNumeroPersonas(dto.getNumeroPersonas());
        reserva.setEstado(EstadoReserva.PENDIENTE);
        reserva.setUsuario(usuario);

        return reservaRepo.save(reserva);
    }

    // ADMIN: ver todas
    public List<Reserva> listarTodas() {
        return reservaRepo.findAll();
    }

    // Cancelar reserva
    public Reserva cancelar(Long id) {
        Reserva r = reservaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));

        r.setEstado(EstadoReserva.CANCELADA);
        return reservaRepo.save(r);
    }
}

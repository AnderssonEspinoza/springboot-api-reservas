package com.api.apireservas.controller;


import com.api.apireservas.dto.CrearReservaDTO;
import com.api.apireservas.model.Reserva;
import com.api.apireservas.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservas")
public class ReservaController {
    private final ReservaService service;

    public ReservaController(ReservaService service) {this.service = service;}

    @PostMapping
    public Reserva crear(@RequestBody @Valid CrearReservaDTO dto){
        return service.crear(dto);
    }

    @GetMapping
    public List<Reserva> listar(){
        return service.listarTodas();
    }

    @PutMapping("/{id}/cancelar")
    public Reserva cancelar(@PathVariable Long id){
        return service.cancelar(id);
    }
}

package com.api.apireservas.controller;

import com.api.apireservas.model.Usuario;
import com.api.apireservas.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioRepository repo;

    public UsuarioController(UsuarioRepository repo) {
        this.repo = repo;
    }

    //Crear usuario
    @PostMapping
    public Usuario crear(@RequestBody @Valid Usuario usuario){
        return repo.save(usuario);
    }

    // Listar usuarios
    @GetMapping
    public List<Usuario> listar() {
        return repo.findAll();
    }
}

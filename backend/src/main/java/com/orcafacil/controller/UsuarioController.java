package com.orcafacil.controller;

import com.orcafacil.dto.UsuarioCreateDTO;
import com.orcafacil.dto.UsuarioResponseDTO;
import com.orcafacil.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponseDTO cadastrar(@Valid @RequestBody UsuarioCreateDTO dto) {
        return usuarioService.cadastrar(dto);
    }
}
package com.orcafacil.controller;

import com.orcafacil.dto.ClienteCreateDTO;
import com.orcafacil.dto.ClienteResponseDTO;
import com.orcafacil.dto.ClienteUpdateDTO;
import com.orcafacil.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClienteResponseDTO criar(@Valid @RequestBody ClienteCreateDTO dto) {
        return clienteService.criar(dto);
    }

    @GetMapping
    public List<ClienteResponseDTO> listar(@RequestParam Long usuarioId,
                                           @RequestParam(required = false) String nome) {
        return clienteService.listar(usuarioId, nome);
    }

    @GetMapping("/{id}")
    public ClienteResponseDTO buscar(@PathVariable Long id) {
        return clienteService.buscar(id);
    }

    @PutMapping("/{id}")
    public ClienteResponseDTO atualizar(@PathVariable Long id,
                                        @Valid @RequestBody ClienteUpdateDTO dto) {
        return clienteService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        clienteService.excluir(id);
    }
}
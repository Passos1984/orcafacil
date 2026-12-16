package com.orcafacil.service;

import com.orcafacil.dto.ClienteCreateDTO;
import com.orcafacil.dto.ClienteResponseDTO;
import com.orcafacil.dto.ClienteUpdateDTO;
import com.orcafacil.entity.Cliente;
import com.orcafacil.entity.Usuario;
import com.orcafacil.repository.ClienteRepository;
import com.orcafacil.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final UsuarioRepository usuarioRepository;

    public ClienteService(ClienteRepository clienteRepository, UsuarioRepository usuarioRepository) {
        this.clienteRepository = clienteRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public ClienteResponseDTO criar(ClienteCreateDTO dto) {
        Usuario usuario = buscarUsuario(dto.usuarioId());
        Cliente cliente = new Cliente(dto.nome(), dto.telefone(), dto.email(), dto.endereco(), usuario);
        cliente = clienteRepository.save(cliente);
        return toResponse(cliente);
    }

    public List<ClienteResponseDTO> listar(Long usuarioId, String nome) {
        Usuario usuario = buscarUsuario(usuarioId);
        List<Cliente> clientes;
        if (nome == null || nome.isBlank()) {
            clientes = clienteRepository.findByUsuario(usuario);
        } else {
            clientes = clienteRepository.findByNomeContainingIgnoreCaseAndUsuario(nome, usuario);
        }
        return clientes.stream().map(this::toResponse).toList();
    }

    public ClienteResponseDTO buscar(Long id) {
        return toResponse(buscarCliente(id));
    }

    @Transactional
    public ClienteResponseDTO atualizar(Long id, ClienteUpdateDTO dto) {
        Cliente cliente = buscarCliente(id);
        cliente.setNome(dto.nome());
        cliente.setTelefone(dto.telefone());
        cliente.setEmail(dto.email());
        cliente.setEndereco(dto.endereco());
        return toResponse(cliente);
    }

    @Transactional
    public void excluir(Long id) {
        Cliente cliente = buscarCliente(id);
        clienteRepository.delete(cliente);
    }

    private Usuario buscarUsuario(Long usuarioId) {
        return usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado"));
    }

    private Cliente buscarCliente(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado"));
    }

    private ClienteResponseDTO toResponse(Cliente cliente) {
        return new ClienteResponseDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getTelefone(),
                cliente.getEmail(),
                cliente.getEndereco());
    }
}
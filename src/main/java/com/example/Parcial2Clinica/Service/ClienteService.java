package com.example.Parcial2Clinica.Service;

import com.example.Parcial2Clinica.Model.Cliente;
import com.example.Parcial2Clinica.Repository.ClienteRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    public Optional<Cliente> buscarPorId(Integer id) {
        return clienteRepository.findById(id);
    }

    public Cliente crear(Cliente cliente) {
        if (clienteRepository.findByDocumento(cliente.getDocumento()).isPresent()) {
            throw new RuntimeException("Ya existe un cliente con ese documento");
        }
        return clienteRepository.save(cliente);
    }

    public Cliente actualizar(Integer id, Cliente cliente) {
        Cliente existente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        existente.setNombre(cliente.getNombre());
        existente.setDocumento(cliente.getDocumento());
        existente.setTelefono(cliente.getTelefono());
        existente.setCorreo(cliente.getCorreo());
        existente.setDireccion(cliente.getDireccion());
        return clienteRepository.save(existente);
    }

    public void eliminar(Integer id) {
        clienteRepository.deleteById(id);
    }
}

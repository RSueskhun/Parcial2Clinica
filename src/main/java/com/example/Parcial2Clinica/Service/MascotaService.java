package com.example.Parcial2Clinica.Service;

import com.example.Parcial2Clinica.Model.Cliente;
import com.example.Parcial2Clinica.Model.Mascota;
import com.example.Parcial2Clinica.Repository.ClienteRepository;
import com.example.Parcial2Clinica.Repository.MascotaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MascotaService {

    private final MascotaRepository mascotaRepository;
    private final ClienteRepository clienteRepository;

    public MascotaService(MascotaRepository mascotaRepository, ClienteRepository clienteRepository) {
        this.mascotaRepository = mascotaRepository;
        this.clienteRepository = clienteRepository;
    }

    public List<Mascota> listarTodas() {
        return mascotaRepository.findAll();
    }

    public Mascota buscarPorId(Integer id) {
        return mascotaRepository.findById(id).orElse(null);
    }

    public Mascota crear(Mascota mascota) {
        Cliente cliente = clienteRepository.findById(mascota.getCliente().getIdCliente())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        mascota.setCliente(cliente);
        return mascotaRepository.save(mascota);
    }

    public Mascota actualizar(Integer id, Mascota mascota) {
        Mascota existente = mascotaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mascota no encontrada"));
        existente.setNombre(mascota.getNombre());
        existente.setEspecie(mascota.getEspecie());
        existente.setRaza(mascota.getRaza());
        existente.setSexo(mascota.getSexo());
        existente.setFechaNac(mascota.getFechaNac());
        existente.setCliente(mascota.getCliente());
        return mascotaRepository.save(existente);
    }

    public void eliminar(Integer id) {
        mascotaRepository.deleteById(id);
    }

    public List<Mascota> listarPorDocumentoCliente(String documento) {
        return mascotaRepository.findMascotasByClienteDocumento(documento);
    }

    public List<Object[]> contarPorEspecie() {
        return mascotaRepository.countMascotasGroupByEspecie();
    }
}

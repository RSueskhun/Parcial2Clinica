package com.example.Parcial2Clinica.Service;

import com.example.Parcial2Clinica.Model.Veterinario;
import com.example.Parcial2Clinica.Repository.VeterinarioRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VeterinarioService {

    private final VeterinarioRepository veterinarioRepository;

    public VeterinarioService(VeterinarioRepository veterinarioRepository) {
        this.veterinarioRepository = veterinarioRepository;
    }

    public List<Veterinario> listarTodos() {
        return veterinarioRepository.findAll();
    }

    public Veterinario buscarPorId(Integer id) {
        return veterinarioRepository.findById(id).orElse(null);
    }

    public Veterinario crear(Veterinario veterinario) {
        if (veterinarioRepository.findByRegistroProfesional(veterinario.getRegistroProfesional()).isPresent()) {
            throw new RuntimeException("Ya existe un veterinario con ese registro profesional");
        }
        return veterinarioRepository.save(veterinario);
    }

    public Veterinario actualizar(Integer id, Veterinario veterinario) {
        Veterinario existente = veterinarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Veterinario no encontrado"));
        existente.setNombre(veterinario.getNombre());
        existente.setEspecialidad(veterinario.getEspecialidad());
        existente.setRegistroProfesional(veterinario.getRegistroProfesional());
        return veterinarioRepository.save(existente);
    }

    public void eliminar(Integer id) {
        veterinarioRepository.deleteById(id);
    }
}

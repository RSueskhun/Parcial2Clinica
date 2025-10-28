package com.example.Parcial2Clinica.Service;

import com.example.Parcial2Clinica.Model.Cita;
import com.example.Parcial2Clinica.Model.Mascota;
import com.example.Parcial2Clinica.Model.Veterinario;
import com.example.Parcial2Clinica.Repository.CitaRepository;
import com.example.Parcial2Clinica.Repository.MascotaRepository;
import com.example.Parcial2Clinica.Repository.VeterinarioRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CitaService {

    private final CitaRepository citaRepository;
    private final MascotaRepository mascotaRepository;
    private final VeterinarioRepository veterinarioRepository;

    public CitaService(CitaRepository citaRepository, MascotaRepository mascotaRepository, VeterinarioRepository veterinarioRepository) {
        this.citaRepository = citaRepository;
        this.mascotaRepository = mascotaRepository;
        this.veterinarioRepository = veterinarioRepository;
    }

    public List<Cita> listarTodas() {
        return citaRepository.findAll();
    }

    public Cita buscarPorId(Integer id) {
        return citaRepository.findById(id).orElse(null);
    }

    public Cita crear(Cita cita) {
        Mascota mascota = mascotaRepository.findById(cita.getMascota().getIdMascota())
                .orElseThrow(() -> new RuntimeException("Mascota no encontrada"));
        Veterinario veterinario = veterinarioRepository.findById(cita.getVeterinario().getIdVeterinario())
                .orElseThrow(() -> new RuntimeException("Veterinario no encontrado"));

        cita.setMascota(mascota);
        cita.setVeterinario(veterinario);
        if (cita.getEstado() == null) cita.setEstado("Programada");

        return citaRepository.save(cita);
    }

    public Cita actualizar(Integer id, Cita cita) {
        Cita existente = citaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada"));
        existente.setFechaHora(cita.getFechaHora());
        existente.setMotivo(cita.getMotivo());
        existente.setEstado(cita.getEstado());
        existente.setMascota(cita.getMascota());
        existente.setVeterinario(cita.getVeterinario());
        return citaRepository.save(existente);
    }

    public void eliminar(Integer id) {
        citaRepository.deleteById(id);
    }

    public List<Cita> citasPendientesPorVeterinario(Integer idVeterinario, LocalDateTime desde) {
        return citaRepository.findCitasPendientesByVeterinario(idVeterinario, desde.toString());
    }

    public List<Object[]> historialPorMascota(Integer idMascota) {
        return citaRepository.findCitasByMascotaWithVeterinario(idMascota);
    }

    public List<Object[]> veterinariosMasCitas() {
        return citaRepository.findVeterinariosConMasCitas();
    }
}

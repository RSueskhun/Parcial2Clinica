package com.example.Parcial2Clinica.Repository;

import com.example.Parcial2Clinica.Model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Integer> {

    @Query(value = "SELECT * FROM Cita WHERE id_veterinario = ?1 AND estado = 'Programada' AND fecha_hora >= ?2", nativeQuery = true)
    List<Cita> findCitasPendientesByVeterinario(Integer idVeterinario, String fechaHoraIso);

    @Query(value = "SELECT c.id_cita, c.fecha_hora, c.motivo, c.estado, v.id_veterinario, v.nombre AS veterinario_nombre, v.registro_profesional " +
            "FROM Cita c JOIN Veterinario v ON c.id_veterinario = v.id_veterinario WHERE c.id_mascota = ?1 ORDER BY c.fecha_hora", nativeQuery = true)
    List<Object[]> findCitasByMascotaWithVeterinario(Integer idMascota);

    @Query(value = "SELECT v.id_veterinario, v.nombre, COUNT(c.id_cita) AS total FROM Veterinario v LEFT JOIN Cita c ON v.id_veterinario = c.id_veterinario GROUP BY v.id_veterinario, v.nombre ORDER BY total DESC", nativeQuery = true)
    List<Object[]> findVeterinariosConMasCitas();
}

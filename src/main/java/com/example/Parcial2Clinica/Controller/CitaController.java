package com.example.Parcial2Clinica.Controller;

import com.example.Parcial2Clinica.Model.Cita;
import com.example.Parcial2Clinica.Service.CitaService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/citas")
public class CitaController {

    private final CitaService citaService;

    public CitaController(CitaService citaService) {
        this.citaService = citaService;
    }

    @GetMapping
    public List<Cita> listar() {
        return citaService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cita> obtener(@PathVariable Integer id) {
        Cita c = citaService.buscarPorId(id);
        return c != null ? ResponseEntity.ok(c) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Cita cita) {
        try {
            return ResponseEntity.ok(citaService.crear(cita));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @RequestBody Cita cita) {
        try {
            return ResponseEntity.ok(citaService.actualizar(id, cita));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        citaService.eliminar(id);
        return ResponseEntity.ok().build();
    }

    // Consultas nativas del parcial
    @GetMapping("/pendientes/{idVeterinario}")
    public List<Cita> citasPendientesPorVeterinario(
            @PathVariable Integer idVeterinario,
            @RequestParam("desde") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime desde) {
        return citaService.citasPendientesPorVeterinario(idVeterinario, desde);
    }

    @GetMapping("/mascota/{idMascota}/historial")
    public List<Object[]> historialPorMascota(@PathVariable Integer idMascota) {
        return citaService.historialPorMascota(idMascota);
    }

    @GetMapping("/estadisticas/veterinarios-mas-citas")
    public List<Object[]> veterinariosMasCitas() {
        return citaService.veterinariosMasCitas();
    }
}

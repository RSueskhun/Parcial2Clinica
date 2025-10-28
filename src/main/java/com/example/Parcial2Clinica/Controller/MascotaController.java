package com.example.Parcial2Clinica.Controller;

import com.example.Parcial2Clinica.Model.Mascota;
import com.example.Parcial2Clinica.Service.MascotaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/mascotas")
public class MascotaController {

    private final MascotaService mascotaService;

    public MascotaController(MascotaService mascotaService) {
        this.mascotaService = mascotaService;
    }

    @GetMapping
    public List<Mascota> listar() {
        return mascotaService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mascota> obtener(@PathVariable Integer id) {
        Mascota mascota = mascotaService.buscarPorId(id);
        return mascota != null ? ResponseEntity.ok(mascota) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Mascota mascota) {
        try {
            return ResponseEntity.ok(mascotaService.crear(mascota));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @RequestBody Mascota mascota) {
        try {
            return ResponseEntity.ok(mascotaService.actualizar(id, mascota));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        mascotaService.eliminar(id);
        return ResponseEntity.ok().build();
    }

    // Consultas nativas del parcial
    @GetMapping("/cliente/documento/{documento}")
    public List<Mascota> listarPorDocumentoCliente(@PathVariable String documento) {
        return mascotaService.listarPorDocumentoCliente(documento);
    }

    @GetMapping("/estadisticas/por-especie")
    public List<Object[]> contarPorEspecie() {
        return mascotaService.contarPorEspecie();
    }
}

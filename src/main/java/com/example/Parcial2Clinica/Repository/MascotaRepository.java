package com.example.Parcial2Clinica.Repository;

import com.example.Parcial2Clinica.Model.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MascotaRepository extends JpaRepository<Mascota, Integer> {

    @Query(value = "SELECT m.* FROM Mascota m JOIN Cliente c ON m.id_cliente = c.id_cliente WHERE c.documento = ?1", nativeQuery = true)
    List<Mascota> findMascotasByClienteDocumento(String documento);

    @Query(value = "SELECT especie, COUNT(*) AS total FROM Mascota GROUP BY especie", nativeQuery = true)
    List<Object[]> countMascotasGroupByEspecie();
}

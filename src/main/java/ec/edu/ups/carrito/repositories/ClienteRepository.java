package ec.edu.ups.carrito.repositories;

import ec.edu.ups.carrito.models.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Optional<Cliente> findByIdentificacion(String identificacion);

    boolean existsByIdentificacion(String identificacion);

    // Coincidencia parcial en nombres O apellidos, sin distinguir mayusculas
    @Query("""
            SELECT c FROM Cliente c
            WHERE LOWER(c.nombres) LIKE LOWER(CONCAT('%', :texto, '%'))
               OR LOWER(c.apellidos) LIKE LOWER(CONCAT('%', :texto, '%'))
            ORDER BY c.apellidos, c.nombres
            """)
    List<Cliente> buscarPorNombresOApellidos(@Param("texto") String texto);
}

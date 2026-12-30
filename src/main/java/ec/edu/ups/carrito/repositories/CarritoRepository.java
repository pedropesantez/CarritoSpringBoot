package ec.edu.ups.carrito.repositories;

import ec.edu.ups.carrito.models.Carrito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

// JOIN FETCH trae el carrito y su cliente en una sola consulta (evita el problema N+1)
public interface CarritoRepository extends JpaRepository<Carrito, Long> {

    @Query("SELECT c FROM Carrito c JOIN FETCH c.cliente ORDER BY c.id")
    List<Carrito> buscarTodosConCliente();

    @Query("SELECT c FROM Carrito c JOIN FETCH c.cliente WHERE c.id = :id")
    Optional<Carrito> buscarPorIdConCliente(@Param("id") Long id);

    @Query("""
            SELECT c FROM Carrito c JOIN FETCH c.cliente cl
            WHERE cl.identificacion = :identificacion
            ORDER BY c.id
            """)
    List<Carrito> buscarPorCliente(@Param("identificacion") String identificacion);
}

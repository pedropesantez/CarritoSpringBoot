package ec.edu.ups.carrito.repositories;

import ec.edu.ups.carrito.models.DetalleCarrito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface DetalleCarritoRepository extends JpaRepository<DetalleCarrito, Long> {

    @Query("""
            SELECT d FROM DetalleCarrito d JOIN FETCH d.producto
            WHERE d.carrito.id = :carritoId
            ORDER BY d.id
            """)
    List<DetalleCarrito> buscarPorCarrito(@Param("carritoId") Long carritoId);

    @Query("""
            SELECT d FROM DetalleCarrito d JOIN FETCH d.producto p
            WHERE d.carrito.id = :carritoId AND p.codigo = :codigo
            """)
    Optional<DetalleCarrito> buscarPorCarritoYProducto(@Param("carritoId") Long carritoId,
                                                       @Param("codigo") String codigo);
}

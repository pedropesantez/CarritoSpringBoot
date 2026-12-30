package ec.edu.ups.carrito.repositories;

import ec.edu.ups.carrito.models.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    Optional<Producto> findByCodigo(String codigo);

    boolean existsByCodigo(String codigo);

    List<Producto> findByNombreContainingIgnoreCase(String nombre);

    // Between incluye los dos extremos: min <= precio <= max
    List<Producto> findByPrecioBetweenOrderByPrecioAsc(BigDecimal min, BigDecimal max);
}

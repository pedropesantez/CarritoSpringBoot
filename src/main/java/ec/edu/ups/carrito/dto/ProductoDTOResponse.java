package ec.edu.ups.carrito.dto;

import java.math.BigDecimal;

public record ProductoDTOResponse(
        String codigo,
        String nombre,
        String descripcion,
        BigDecimal precio,
        Integer cantidadDisponible) {
}

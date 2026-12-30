package ec.edu.ups.carrito.dto;

import java.math.BigDecimal;

public record DetalleDTOResponse(
        String codigo,
        String nombre,
        BigDecimal precioUnitario,
        Integer cantidad) {
}

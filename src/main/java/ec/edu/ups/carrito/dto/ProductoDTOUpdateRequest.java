package ec.edu.ups.carrito.dto;

import java.math.BigDecimal;

// No incluye el codigo: llega en la URI y no se puede cambiar
public record ProductoDTOUpdateRequest(
        String nombre,
        String descripcion,
        BigDecimal precio,
        Integer cantidadDisponible) {
}

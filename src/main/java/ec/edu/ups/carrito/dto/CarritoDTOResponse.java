package ec.edu.ups.carrito.dto;

import java.time.LocalDateTime;

public record CarritoDTOResponse(
        Long id,
        LocalDateTime fechaCreacion,
        ClienteDTOResponse cliente) {
}

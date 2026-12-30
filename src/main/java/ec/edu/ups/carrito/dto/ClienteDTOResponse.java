package ec.edu.ups.carrito.dto;

public record ClienteDTOResponse(
        String identificacion,
        String nombres,
        String apellidos,
        String correo,
        String direccion,
        String telefono) {
}

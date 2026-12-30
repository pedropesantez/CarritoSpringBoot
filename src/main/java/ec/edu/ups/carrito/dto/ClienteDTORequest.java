package ec.edu.ups.carrito.dto;

public record ClienteDTORequest(
        String identificacion,
        String nombres,
        String apellidos,
        String correo,
        String direccion,
        String telefono) {
}

package ec.edu.ups.carrito.dto;

// No incluye la identificacion: llega en la URI y no se puede cambiar
public record ClienteDTOUpdateRequest(
        String nombres,
        String apellidos,
        String correo,
        String direccion,
        String telefono) {
}

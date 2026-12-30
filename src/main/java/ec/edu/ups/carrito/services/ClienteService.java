package ec.edu.ups.carrito.services;

import ec.edu.ups.carrito.dto.ClienteDTORequest;
import ec.edu.ups.carrito.dto.ClienteDTOResponse;
import ec.edu.ups.carrito.dto.ClienteDTOUpdateRequest;
import ec.edu.ups.carrito.exceptions.ConflictException;
import ec.edu.ups.carrito.exceptions.NotFoundException;
import ec.edu.ups.carrito.models.Cliente;
import ec.edu.ups.carrito.repositories.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ClienteDTOResponse save(ClienteDTORequest request) {
        if (repository.existsByIdentificacion(request.identificacion())) {
            throw new ConflictException("Ya existe un cliente con identificación " + request.identificacion());
        }
        Cliente cliente = new Cliente(request.identificacion(), request.nombres(), request.apellidos(),
                request.correo(), request.direccion(), request.telefono());
        return toResponse(repository.save(cliente));
    }

    @Transactional
    public ClienteDTOResponse update(String identificacion, ClienteDTOUpdateRequest request) {
        Cliente cliente = findClienteOrThrow(identificacion);
        cliente.setNombres(request.nombres());
        cliente.setApellidos(request.apellidos());
        cliente.setCorreo(request.correo());
        cliente.setDireccion(request.direccion());
        cliente.setTelefono(request.telefono());
        return toResponse(repository.save(cliente));
    }

    public ClienteDTOResponse findByIdentificacion(String identificacion) {
        return toResponse(findClienteOrThrow(identificacion));
    }

    public List<ClienteDTOResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public List<ClienteDTOResponse> search(String texto) {
        return repository.buscarPorNombresOApellidos(texto).stream().map(this::toResponse).toList();
    }

    // Los dos metodos siguientes tambien los usa CarritoService (mismo paquete)
    Cliente findClienteOrThrow(String identificacion) {
        return repository.findByIdentificacion(identificacion)
                .orElseThrow(() -> new NotFoundException("No existe un cliente con identificación " + identificacion));
    }

    ClienteDTOResponse toResponse(Cliente c) {
        return new ClienteDTOResponse(c.getIdentificacion(), c.getNombres(), c.getApellidos(),
                c.getCorreo(), c.getDireccion(), c.getTelefono());
    }
}

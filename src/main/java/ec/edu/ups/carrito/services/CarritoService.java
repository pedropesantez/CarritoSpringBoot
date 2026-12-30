package ec.edu.ups.carrito.services;

import ec.edu.ups.carrito.dto.CantidadDTORequest;
import ec.edu.ups.carrito.dto.CarritoDTORequest;
import ec.edu.ups.carrito.dto.CarritoDTOResponse;
import ec.edu.ups.carrito.dto.DetalleDTORequest;
import ec.edu.ups.carrito.dto.DetalleDTOResponse;
import ec.edu.ups.carrito.exceptions.ConflictException;
import ec.edu.ups.carrito.exceptions.NotFoundException;
import ec.edu.ups.carrito.models.Carrito;
import ec.edu.ups.carrito.models.Cliente;
import ec.edu.ups.carrito.models.DetalleCarrito;
import ec.edu.ups.carrito.models.Producto;
import ec.edu.ups.carrito.repositories.CarritoRepository;
import ec.edu.ups.carrito.repositories.DetalleCarritoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CarritoService {

    private final CarritoRepository carritoRepository;
    private final DetalleCarritoRepository detalleRepository;
    private final ClienteService clienteService;
    private final ProductoService productoService;

    public CarritoService(CarritoRepository carritoRepository, DetalleCarritoRepository detalleRepository,
                          ClienteService clienteService, ProductoService productoService) {
        this.carritoRepository = carritoRepository;
        this.detalleRepository = detalleRepository;
        this.clienteService = clienteService;
        this.productoService = productoService;
    }

    @Transactional
    public CarritoDTOResponse save(CarritoDTORequest request) {
        Cliente cliente = clienteService.findClienteOrThrow(request.identificacionCliente());
        return toResponse(carritoRepository.save(new Carrito(cliente)));
    }

    public List<CarritoDTOResponse> findAll() {
        return carritoRepository.buscarTodosConCliente().stream().map(this::toResponse).toList();
    }

    public CarritoDTOResponse findById(Long id) {
        return toResponse(findCarritoOrThrow(id));
    }

    // Cliente inexistente: 404. Cliente que existe pero no tiene carritos: lista vacia.
    public List<CarritoDTOResponse> findByCliente(String identificacion) {
        clienteService.findClienteOrThrow(identificacion);
        return carritoRepository.buscarPorCliente(identificacion).stream().map(this::toResponse).toList();
    }

    @Transactional
    public DetalleDTOResponse addProducto(Long carritoId, DetalleDTORequest request) {
        Carrito carrito = findCarritoOrThrow(carritoId);
        Producto producto = productoService.findProductoOrThrow(request.codigoProducto());
        if (detalleRepository.buscarPorCarritoYProducto(carritoId, producto.getCodigo()).isPresent()) {
            throw new ConflictException("El producto " + producto.getCodigo() + " ya está en el carrito "
                    + carritoId + "; use PUT para cambiar su cantidad");
        }
        return toResponse(detalleRepository.save(new DetalleCarrito(carrito, producto, request.cantidad())));
    }

    @Transactional
    public DetalleDTOResponse updateCantidad(Long carritoId, String codigoProducto, CantidadDTORequest request) {
        findCarritoOrThrow(carritoId);
        DetalleCarrito detalle = detalleRepository.buscarPorCarritoYProducto(carritoId, codigoProducto)
                .orElseThrow(() -> new NotFoundException("El producto " + codigoProducto
                        + " no está en el carrito " + carritoId));
        detalle.setCantidad(request.cantidad());
        return toResponse(detalleRepository.save(detalle));
    }

    public List<DetalleDTOResponse> findProductos(Long carritoId) {
        findCarritoOrThrow(carritoId);
        return detalleRepository.buscarPorCarrito(carritoId).stream().map(this::toResponse).toList();
    }

    private Carrito findCarritoOrThrow(Long id) {
        return carritoRepository.buscarPorIdConCliente(id)
                .orElseThrow(() -> new NotFoundException("No existe un carrito con id " + id));
    }

    private CarritoDTOResponse toResponse(Carrito c) {
        return new CarritoDTOResponse(c.getId(), c.getFechaCreacion(), clienteService.toResponse(c.getCliente()));
    }

    private DetalleDTOResponse toResponse(DetalleCarrito d) {
        Producto p = d.getProducto();
        return new DetalleDTOResponse(p.getCodigo(), p.getNombre(), p.getPrecio(), d.getCantidad());
    }
}

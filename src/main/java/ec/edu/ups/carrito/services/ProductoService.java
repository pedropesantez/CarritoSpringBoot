package ec.edu.ups.carrito.services;

import ec.edu.ups.carrito.dto.ProductoDTORequest;
import ec.edu.ups.carrito.dto.ProductoDTOResponse;
import ec.edu.ups.carrito.dto.ProductoDTOUpdateRequest;
import ec.edu.ups.carrito.exceptions.ConflictException;
import ec.edu.ups.carrito.exceptions.NotFoundException;
import ec.edu.ups.carrito.models.Producto;
import ec.edu.ups.carrito.repositories.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ProductoDTOResponse save(ProductoDTORequest request) {
        if (repository.existsByCodigo(request.codigo())) {
            throw new ConflictException("Ya existe un producto con código " + request.codigo());
        }
        Producto producto = new Producto(request.codigo(), request.nombre(), request.descripcion(),
                request.precio(), request.cantidadDisponible());
        return toResponse(repository.save(producto));
    }

    @Transactional
    public ProductoDTOResponse update(String codigo, ProductoDTOUpdateRequest request) {
        Producto producto = findProductoOrThrow(codigo);
        producto.setNombre(request.nombre());
        producto.setDescripcion(request.descripcion());
        producto.setPrecio(request.precio());
        producto.setCantidadDisponible(request.cantidadDisponible());
        return toResponse(repository.save(producto));
    }

    public ProductoDTOResponse findByCodigo(String codigo) {
        return toResponse(findProductoOrThrow(codigo));
    }

    public List<ProductoDTOResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public List<ProductoDTOResponse> findByNombre(String nombre) {
        return repository.findByNombreContainingIgnoreCase(nombre).stream().map(this::toResponse).toList();
    }

    public List<ProductoDTOResponse> findByPrecio(BigDecimal min, BigDecimal max) {
        return repository.findByPrecioBetweenOrderByPrecioAsc(min, max).stream().map(this::toResponse).toList();
    }

    // Tambien lo usa CarritoService (mismo paquete)
    Producto findProductoOrThrow(String codigo) {
        return repository.findByCodigo(codigo)
                .orElseThrow(() -> new NotFoundException("No existe un producto con código " + codigo));
    }

    private ProductoDTOResponse toResponse(Producto p) {
        return new ProductoDTOResponse(p.getCodigo(), p.getNombre(), p.getDescripcion(),
                p.getPrecio(), p.getCantidadDisponible());
    }
}

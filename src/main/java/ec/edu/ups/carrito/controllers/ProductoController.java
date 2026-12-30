package ec.edu.ups.carrito.controllers;

import ec.edu.ups.carrito.dto.ProductoDTORequest;
import ec.edu.ups.carrito.dto.ProductoDTOResponse;
import ec.edu.ups.carrito.dto.ProductoDTOUpdateRequest;
import ec.edu.ups.carrito.services.ProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ProductoDTOResponse> create(@RequestBody ProductoDTORequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(request));
    }

    @PutMapping("/{codigo}")
    public ResponseEntity<ProductoDTOResponse> update(@PathVariable String codigo,
                                                      @RequestBody ProductoDTOUpdateRequest request) {
        return ResponseEntity.ok(service.update(codigo, request));
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<ProductoDTOResponse> getByCodigo(@PathVariable String codigo) {
        return ResponseEntity.ok(service.findByCodigo(codigo));
    }

    @GetMapping
    public ResponseEntity<List<ProductoDTOResponse>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<ProductoDTOResponse>> getByNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(service.findByNombre(nombre));
    }

    @GetMapping("/precio")
    public ResponseEntity<List<ProductoDTOResponse>> getByPrecio(@RequestParam BigDecimal min,
                                                                 @RequestParam BigDecimal max) {
        return ResponseEntity.ok(service.findByPrecio(min, max));
    }
}

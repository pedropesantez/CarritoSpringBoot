package ec.edu.ups.carrito.controllers;

import ec.edu.ups.carrito.dto.CantidadDTORequest;
import ec.edu.ups.carrito.dto.CarritoDTORequest;
import ec.edu.ups.carrito.dto.CarritoDTOResponse;
import ec.edu.ups.carrito.dto.DetalleDTORequest;
import ec.edu.ups.carrito.dto.DetalleDTOResponse;
import ec.edu.ups.carrito.services.CarritoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/carritos")
public class CarritoController {

    private final CarritoService service;

    public CarritoController(CarritoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CarritoDTOResponse> create(@RequestBody CarritoDTORequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(request));
    }

    @GetMapping
    public ResponseEntity<List<CarritoDTOResponse>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CarritoDTOResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping("/{id}/productos")
    public ResponseEntity<DetalleDTOResponse> addProducto(@PathVariable Long id,
                                                          @RequestBody DetalleDTORequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addProducto(id, request));
    }

    @PutMapping("/{id}/productos/{codigoProducto}")
    public ResponseEntity<DetalleDTOResponse> updateCantidad(@PathVariable Long id,
                                                             @PathVariable String codigoProducto,
                                                             @RequestBody CantidadDTORequest request) {
        return ResponseEntity.ok(service.updateCantidad(id, codigoProducto, request));
    }

    @GetMapping("/{id}/productos")
    public ResponseEntity<List<DetalleDTOResponse>> getProductos(@PathVariable Long id) {
        return ResponseEntity.ok(service.findProductos(id));
    }
}

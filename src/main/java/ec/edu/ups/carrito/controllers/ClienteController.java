package ec.edu.ups.carrito.controllers;

import ec.edu.ups.carrito.dto.CarritoDTOResponse;
import ec.edu.ups.carrito.dto.ClienteDTORequest;
import ec.edu.ups.carrito.dto.ClienteDTOResponse;
import ec.edu.ups.carrito.dto.ClienteDTOUpdateRequest;
import ec.edu.ups.carrito.services.CarritoService;
import ec.edu.ups.carrito.services.ClienteService;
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

import java.util.List;

@RestController
@RequestMapping("/api/v1/clientes")
public class ClienteController {

    private final ClienteService service;
    private final CarritoService carritoService;

    public ClienteController(ClienteService service, CarritoService carritoService) {
        this.service = service;
        this.carritoService = carritoService;
    }

    @PostMapping
    public ResponseEntity<ClienteDTOResponse> create(@RequestBody ClienteDTORequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(request));
    }

    @PutMapping("/{identificacion}")
    public ResponseEntity<ClienteDTOResponse> update(@PathVariable String identificacion,
                                                     @RequestBody ClienteDTOUpdateRequest request) {
        return ResponseEntity.ok(service.update(identificacion, request));
    }

    @GetMapping("/{identificacion}")
    public ResponseEntity<ClienteDTOResponse> getByIdentificacion(@PathVariable String identificacion) {
        return ResponseEntity.ok(service.findByIdentificacion(identificacion));
    }

    @GetMapping
    public ResponseEntity<List<ClienteDTOResponse>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<ClienteDTOResponse>> search(@RequestParam String texto) {
        return ResponseEntity.ok(service.search(texto));
    }

    @GetMapping("/{identificacion}/carritos")
    public ResponseEntity<List<CarritoDTOResponse>> getCarritos(@PathVariable String identificacion) {
        return ResponseEntity.ok(carritoService.findByCliente(identificacion));
    }
}

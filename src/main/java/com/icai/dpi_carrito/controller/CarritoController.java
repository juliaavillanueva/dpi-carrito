package com.icai.dpi_carrito.controller;

import com.icai.dpi_carrito.dto.CrearCarritoRequest;
import com.icai.dpi_carrito.dto.LineaCarritoRequest;
import com.icai.dpi_carrito.entity.CarritoEntity;
import com.icai.dpi_carrito.service.CarritoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/carritos")
public class CarritoController {

    private final CarritoService service;

    public CarritoController(CarritoService service) {
        this.service = service;
    }

    // CREATE carrito
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CarritoEntity crearCarrito(@Valid @RequestBody CrearCarritoRequest req) {
        return service.crearCarrito(req);
    }

    // READ ALL
    @GetMapping
    public List<CarritoEntity> listar() {
        return service.listarCarritos();
    }

    // READ ONE
    @GetMapping("/{idCarrito}")
    public CarritoEntity obtener(@PathVariable Long idCarrito) {
        return service.obtenerCarrito(idCarrito);
    }

    // DELETE carrito
    @DeleteMapping("/{idCarrito}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void borrar(@PathVariable Long idCarrito) {
        service.borrarCarrito(idCarrito);
    }

    // ---- NUEVO: añadir línea ----
    @PostMapping("/{idCarrito}/lineas")
    public CarritoEntity anadirLinea(@PathVariable Long idCarrito,
                                     @Valid @RequestBody LineaCarritoRequest req) {
        return service.anadirLinea(idCarrito, req);
    }

    // ---- NUEVO: borrar línea ----
    @DeleteMapping("/{idCarrito}/lineas/{idArticulo}")
    public CarritoEntity borrarLinea(@PathVariable Long idCarrito,
                                     @PathVariable Long idArticulo) {
        return service.borrarLinea(idCarrito, idArticulo);
    }

    @GetMapping("/ping")
    public String ping() { return "OK"; }
}
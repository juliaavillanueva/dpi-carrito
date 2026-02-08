package com.icai.dpi_carrito.controller;


import com.icai.dpi_carrito.dto.CarritoRequest;
import com.icai.dpi_carrito.model.Carrito;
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

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Carrito crear(@Valid @RequestBody CarritoRequest req) {
        return service.crear(req);
    }

    // READ ALL
    @GetMapping
    public List<Carrito> listar() {
        return service.listar();
    }

    // READ ONE
    @GetMapping("/{idCarrito}")
    public Carrito obtener(@PathVariable Long idCarrito) {
        return service.obtener(idCarrito);
    }

    // UPDATE
    @PutMapping("/{idCarrito}")
    public Carrito actualizar(@PathVariable Long idCarrito, @Valid @RequestBody CarritoRequest req) {
        return service.actualizar(idCarrito, req);
    }

    // DELETE
    @DeleteMapping("/{idCarrito}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void borrar(@PathVariable Long idCarrito) {
        service.borrar(idCarrito);
    }

    @GetMapping("/ping")
    public String ping() {
        return "OK";
    }

}

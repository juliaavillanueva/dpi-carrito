package com.icai.dpi_carrito.service;


import com.icai.dpi_carrito.dto.CrearCarritoRequest;
import com.icai.dpi_carrito.model.Carrito;
import com.icai.dpi_carrito.exception.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CarritoService {

    private final Map<Long, Carrito> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    // “Precio” ficticio para calcular precioFinal (puedes cambiarlo si tu profe pide otra cosa)
    private double precioUnitarioFake(Long idArticulo) {
        // Por ejemplo: depende del idArticulo para que cambie
        return 10.0 + (idArticulo % 10); // entre 10 y 19 aprox
    }

    private double calcularPrecioFinal(Long idArticulo, int unidades) {
        return precioUnitarioFake(idArticulo) * unidades;
    }

    public Carrito crear(CrearCarritoRequest req) {
        Long idCarrito = idGenerator.getAndIncrement();
        Double precioFinal = calcularPrecioFinal(req.getIdArticulo(), req.getUnidades());

        Carrito c = new Carrito(
                idCarrito,
                req.getIdArticulo(),
                req.getDescripcion(),
                req.getUnidades(),
                precioFinal
        );

        store.put(idCarrito, c);
        return c;
    }

    public List<Carrito> listar() {
        return new ArrayList<>(store.values());
    }

    public Carrito obtener(Long idCarrito) {
        Carrito c = store.get(idCarrito);
        if (c == null) throw new NotFoundException("No existe carrito con idCarrito=" + idCarrito);
        return c;
    }

    public Carrito actualizar(Long idCarrito, CrearCarritoRequest req) {
        Carrito existente = obtener(idCarrito);

        existente.setIdArticulo(req.getIdArticulo());
        existente.setDescripcion(req.getDescripcion());
        existente.setUnidades(req.getUnidades());
        existente.setPrecioFinal(calcularPrecioFinal(req.getIdArticulo(), req.getUnidades()));

        store.put(idCarrito, existente);
        return existente;
    }

    public void borrar(Long idCarrito) {
        if (store.remove(idCarrito) == null) {
            throw new NotFoundException("No existe carrito con idCarrito=" + idCarrito);
        }
    }
}

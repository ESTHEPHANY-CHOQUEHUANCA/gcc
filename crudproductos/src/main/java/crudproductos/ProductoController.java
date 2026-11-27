package com.ejemplo.crudproductos;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoRepository repository;

    public ProductoController(ProductoRepository repository) {
        this.repository = repository;
    }

    // listar productos
    @GetMapping
    public List<Producto> listar() {
        return repository.findAll();
    }

    // buscar producto por id
    @GetMapping("/{id}")
    public Producto buscar(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Producto no encontrado"));
    }

    // registrar producto
    @PostMapping
    public Producto guardar(@RequestBody Producto producto) {
        producto.setId(null);
        return repository.save(producto);
    }

    // actualizar producto
    @PutMapping("/{id}")
    public Producto actualizar(
            @PathVariable Long id,
            @RequestBody Producto producto) {

        Producto existente = repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Producto no encontrado"));

        existente.setNombre(producto.getNombre());
        existente.setPrecio(producto.getPrecio());
        existente.setStock(producto.getStock());

        return repository.save(existente);
    }

    // eliminar producto
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}

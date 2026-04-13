package soda.api.controller;

import java.util.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import io.swagger.v3.oas.annotations.Operation;

import io.swagger.v3.oas.annotations.tags.Tag;
import soda.api.entity.Product;
import soda.api.service.ProductService;

@CrossOrigin(origins = "*") // Permitir acceso desde cualquier origen
@Tag(name = "Products", description = "API para gestionar productos")
@RestController
@RequestMapping("/products")
public class ProductController {
  @Autowired
  private ProductService productService;

  @GetMapping
  @Operation(summary = "Obtener todas las cagegorías", description = "Devuelve una lista de productoss")
  public List<Product> get() {
    return productService.get();
  }

  @GetMapping("/{id}")
  @Operation(summary = "Obtener una productos por ID", description = "Busca una productos en la base de datos según su ID")
  public Product getById(@PathVariable int id) {
    return productService.getById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
  }

  @PostMapping
  @Operation(summary = "Crear una nueva productos", description = "Agrega una nueva productos a la base de datos")
  public Product add(@RequestBody Product product) {
    return productService.add(product);
  }

  @Operation(summary = "Modificar una productos", description = "Modificauna productos existene en la base de datos")
  @PutMapping("/{id}")
  public Product update(@PathVariable int id, @RequestBody Product product) {
    return productService.update(id, product);
  }

  @Operation(summary = "Eliminar una productos", description = "Eliminauna productosde la base de datos")
  @DeleteMapping("/{id}")
  public void delete(@PathVariable int id) {
    productService.delete(id);
  }
}
package sn.isi.l3gl.api.product_api.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.isi.l3gl.api.product_api.dto.UpdateQuantityRequest;
import sn.isi.l3gl.core.product_core.model.Product;
import sn.isi.l3gl.core.product_core.servive.ProductService;

import java.util.List;
@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;
    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @PostMapping
    public ResponseEntity<Product> createProduct(
            @RequestBody Product product) {
        Product created =
                productService.createProduct(product);
        return new ResponseEntity<>(created,
                HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<Product>> listProducts() {
        List<Product> products =
                productService.listProducts();
        return ResponseEntity.ok(products);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateQuantity(
            @PathVariable Long id,
            @RequestBody UpdateQuantityRequest request) {
        Product updated = productService.updateQuantity(
                id, request.getQuantity());
        return ResponseEntity.ok(updated);
    }
    @GetMapping("/low-stock/count")
    public ResponseEntity<Long> countLowStockProducts() {
        long count =
                productService.countLowStockProducts();
        return ResponseEntity.ok(count);
    }
}
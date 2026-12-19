package dev.pedro.stock_sales.controller;

import dev.pedro.stock_sales.dto.ProductRequest;
import dev.pedro.stock_sales.dto.ProductResponse;
import dev.pedro.stock_sales.dto.ProductStockQuantityRequest;
import dev.pedro.stock_sales.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<Page<ProductResponse>> findAll(@RequestParam(name = "name", required = false) String name,
                                                         @PageableDefault(size = 20, sort = "name") Pageable pageable) {
        Page<ProductResponse> dtos = service.findAll(name, pageable);
        return ResponseEntity.ok().body(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> findById(@PathVariable Long id) {
        ProductResponse dto = service.findById(id);
        return ResponseEntity.ok().body(dto);
    }

    @GetMapping("/barcode")
    public ResponseEntity<ProductResponse> findByBarcode(@RequestParam(name = "barcode") String barcode) {
        ProductResponse dto = service.findByBarcode(barcode);
        return ResponseEntity.ok().body(dto);
    }

    @PostMapping
    public ResponseEntity<ProductResponse> insert(@RequestBody @Valid ProductRequest req) {
        ProductResponse dto = service.insert(req);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequestUri()
                .path("/{id}").buildAndExpand(dto.id()).toUri();
        return ResponseEntity.created(uri).body(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> update(@PathVariable Long id,
                                                  @RequestBody @Valid ProductRequest req) {
        ProductResponse dto = service.update(id, req);
        return ResponseEntity.ok().body(dto);
    }

    @PatchMapping("/{id}/stock/add")
    public ResponseEntity<ProductResponse> addStock(@PathVariable Long id,
                                                    @RequestBody @Valid ProductStockQuantityRequest req) {
        ProductResponse dto = service.addStock(id, req.quantity());
        return ResponseEntity.ok().body(dto);
    }

    @PatchMapping("/{id}/stock/remove")
    public ResponseEntity<ProductResponse> removeStock(@PathVariable Long id,
                                                       @RequestBody @Valid ProductStockQuantityRequest req) {
        ProductResponse dto = service.removeStock(id, req.quantity());
        return ResponseEntity.ok().body(dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

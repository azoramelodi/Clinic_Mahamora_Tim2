package web.Clinic_Mahamora.controller;

import org.springframework.web.bind.annotation.*;
import web.Clinic_Mahamora.entity.ProductEntity;
import web.Clinic_Mahamora.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Menampilkan semua produk
    @GetMapping
    public List<ProductEntity> getAllProducts() {
        return productService.getAllProducts();
    }

    // Menampilkan produk berdasarkan ID
    @GetMapping("/{id}")
    public ProductEntity getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // Menambahkan produk
    @PostMapping
    public ProductEntity createProduct(@RequestBody ProductEntity product) {
        return productService.createProduct(product);
    }

    // Mengubah produk
    @PutMapping("/{id}")
    public ProductEntity updateProduct(@PathVariable Long id,
                                       @RequestBody ProductEntity product) {
        return productService.updateProduct(id, product);
    }

    // Menghapus produk
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "Produk berhasil dihapus";
    }
}
package web.Clinic_Mahamora.service;

import org.springframework.stereotype.Service;
import web.Clinic_Mahamora.entity.ProductEntity;
import web.Clinic_Mahamora.repository.ProductRepository;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Menampilkan semua produk
    public List<ProductEntity> getAllProducts() {
        return productRepository.findAll();
    }

    // Menampilkan produk berdasarkan ID
    public ProductEntity getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produk tidak ditemukan"));
    }

    // Menambahkan produk
    public ProductEntity createProduct(ProductEntity product) {
        return productRepository.save(product);
    }

    // Mengubah produk
    public ProductEntity updateProduct(Long id, ProductEntity product) {

        ProductEntity existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produk tidak ditemukan"));

        existingProduct.setProductName(product.getProductName());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setStock(product.getStock());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setImage(product.getImage());
        existingProduct.setUsage(product.getUsage());

        return productRepository.save(existingProduct);
    }

    // Menghapus produk
    public void deleteProduct(Long id) {

        ProductEntity product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produk tidak ditemukan"));

        productRepository.delete(product);
    }
}
package web.Clinic_Mahamora.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import web.Clinic_Mahamora.entity.ProductEntity;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

}
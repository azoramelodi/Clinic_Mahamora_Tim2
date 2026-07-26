package web.Clinic_Mahamora.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import web.Clinic_Mahamora.entity.ServiceEntity;

public interface ServiceRepository extends JpaRepository<ServiceEntity, Long> {

}
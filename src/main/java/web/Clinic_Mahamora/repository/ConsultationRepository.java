package web.Clinic_Mahamora.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import web.Clinic_Mahamora.entity.ConsultationEntity;

public interface ConsultationRepository extends JpaRepository<ConsultationEntity, Long> {

}
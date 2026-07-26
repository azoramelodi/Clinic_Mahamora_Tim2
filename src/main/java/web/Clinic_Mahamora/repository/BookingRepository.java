package web.Clinic_Mahamora.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import web.Clinic_Mahamora.entity.BookingEntity;

public interface BookingRepository extends JpaRepository<BookingEntity, Long> {

}
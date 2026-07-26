package web.Clinic_Mahamora.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import web.Clinic_Mahamora.entity.UserEntity;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity> findByEmail(String email);

}
package web.Clinic_Mahamora.service;

import org.springframework.stereotype.Service;
import web.Clinic_Mahamora.entity.UserEntity;
import web.Clinic_Mahamora.repository.UserRepository;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // GET ALL
    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }

    // CREATE
    public UserEntity createUser(UserEntity userEntity) {
        return userRepository.save(userEntity);
    }

    // UPDATE
    public UserEntity updateUser(Long id, UserEntity userEntity) {

        UserEntity existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User tidak ditemukan"));

        existingUser.setNama(userEntity.getNama());
        existingUser.setEmail(userEntity.getEmail());
        existingUser.setPassword(userEntity.getPassword());
        existingUser.setRole(userEntity.getRole());

        return userRepository.save(existingUser);
    }

    // DELETE
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
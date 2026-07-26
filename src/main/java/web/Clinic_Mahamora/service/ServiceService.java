package web.Clinic_Mahamora.service;

import org.springframework.stereotype.Service;
import web.Clinic_Mahamora.entity.ServiceEntity;
import web.Clinic_Mahamora.repository.ServiceRepository;

import java.util.List;

@Service
public class ServiceService {

    private final ServiceRepository serviceRepository;

    public ServiceService(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    // Menampilkan semua service
    public List<ServiceEntity> getAllServices() {
        return serviceRepository.findAll();
    }

    // Menampilkan detail service berdasarkan ID
    public ServiceEntity getServiceById(Long id) {
        return serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service tidak ditemukan"));
    }

    // Menambahkan service baru
    public ServiceEntity createService(ServiceEntity serviceEntity) {
        return serviceRepository.save(serviceEntity);
    }

    // Mengupdate service
    public ServiceEntity updateService(Long id, ServiceEntity serviceEntity) {

        ServiceEntity existingService = serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service tidak ditemukan"));

        existingService.setServiceName(serviceEntity.getServiceName());
        existingService.setPrice(serviceEntity.getPrice());
        existingService.setDuration(serviceEntity.getDuration());
        existingService.setDescription(serviceEntity.getDescription());
        existingService.setImage(serviceEntity.getImage());

        // Manfaat
        existingService.setBenefit1(serviceEntity.getBenefit1());
        existingService.setBenefit2(serviceEntity.getBenefit2());
        existingService.setBenefit3(serviceEntity.getBenefit3());
        existingService.setBenefit4(serviceEntity.getBenefit4());

        // Informasi tambahan
        existingService.setDowntime(serviceEntity.getDowntime());
        existingService.setIntervalTime(serviceEntity.getIntervalTime());
        existingService.setSkinType(serviceEntity.getSkinType());

        return serviceRepository.save(existingService);
    }

    // Menghapus service
    public void deleteService(Long id) {
        serviceRepository.deleteById(id);
    }
}
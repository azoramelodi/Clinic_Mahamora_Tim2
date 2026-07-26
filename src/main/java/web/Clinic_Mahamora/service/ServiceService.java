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

    public List<ServiceEntity> getAllServices() {
        return serviceRepository.findAll();
    }

    public ServiceEntity createService(ServiceEntity serviceEntity) {
        return serviceRepository.save(serviceEntity);
    }

    public ServiceEntity updateService(Long id, ServiceEntity serviceEntity) {

        ServiceEntity existingService = serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service tidak ditemukan"));

        existingService.setServiceName(serviceEntity.getServiceName());
        existingService.setPrice(serviceEntity.getPrice());
        existingService.setDuration(serviceEntity.getDuration());
        existingService.setDescription(serviceEntity.getDescription());
        existingService.setImage(serviceEntity.getImage());

        return serviceRepository.save(existingService);
    }

    public void deleteService(Long id) {
        serviceRepository.deleteById(id);
    }
}
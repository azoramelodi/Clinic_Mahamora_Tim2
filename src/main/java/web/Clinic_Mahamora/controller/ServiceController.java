package web.Clinic_Mahamora.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import web.Clinic_Mahamora.entity.ServiceEntity;
import web.Clinic_Mahamora.service.ServiceService;

import java.util.List;

@RestController
public class ServiceController {

    private final ServiceService serviceService;

    public ServiceController(ServiceService serviceService) {
        this.serviceService = serviceService;
    }

    @GetMapping("/services")
    public List<ServiceEntity> getAllServices() {
        return serviceService.getAllServices();
    }

    @PostMapping("/services")
    public ServiceEntity createService(@RequestBody ServiceEntity serviceEntity) {
        return serviceService.createService(serviceEntity);
    }

    @PutMapping("/services/{id}")
    public ServiceEntity updateService(
            @PathVariable Long id,
            @RequestBody ServiceEntity serviceEntity) {

        return serviceService.updateService(id, serviceEntity);
    }

    @DeleteMapping("/services/{id}")
    public String deleteService(@PathVariable Long id) {

        serviceService.deleteService(id);

        return "Service berhasil dihapus";
    }
}
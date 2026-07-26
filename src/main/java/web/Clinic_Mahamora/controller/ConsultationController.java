package web.Clinic_Mahamora.controller;

import org.springframework.web.bind.annotation.*;
import web.Clinic_Mahamora.entity.ConsultationEntity;
import web.Clinic_Mahamora.service.ConsultationService;

import java.util.List;

@RestController
@RequestMapping("/consultations")
public class ConsultationController {

    private final ConsultationService consultationService;

    public ConsultationController(ConsultationService consultationService) {
        this.consultationService = consultationService;
    }

    // Menampilkan semua konsultasi
    @GetMapping
    public List<ConsultationEntity> getAllConsultations() {
        return consultationService.getAllConsultations();
    }

    // Menampilkan konsultasi berdasarkan ID
    @GetMapping("/{id}")
    public ConsultationEntity getConsultationById(@PathVariable Long id) {
        return consultationService.getConsultationById(id);
    }

    // Menambahkan konsultasi
    @PostMapping
    public ConsultationEntity createConsultation(@RequestBody ConsultationEntity consultation) {
        return consultationService.createConsultation(consultation);
    }

    // Mengubah konsultasi
    @PutMapping("/{id}")
    public ConsultationEntity updateConsultation(@PathVariable Long id,
                                                 @RequestBody ConsultationEntity consultation) {
        return consultationService.updateConsultation(id, consultation);
    }

    // Menghapus konsultasi
    @DeleteMapping("/{id}")
    public String deleteConsultation(@PathVariable Long id) {
        consultationService.deleteConsultation(id);
        return "Konsultasi berhasil dihapus";
    }
}
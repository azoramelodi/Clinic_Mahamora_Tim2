package web.Clinic_Mahamora.service;

import org.springframework.stereotype.Service;
import web.Clinic_Mahamora.entity.ConsultationEntity;
import web.Clinic_Mahamora.repository.ConsultationRepository;

import java.util.List;

@Service
public class ConsultationService {

    private final ConsultationRepository consultationRepository;

    public ConsultationService(ConsultationRepository consultationRepository) {
        this.consultationRepository = consultationRepository;
    }

    // Menampilkan semua konsultasi
    public List<ConsultationEntity> getAllConsultations() {
        return consultationRepository.findAll();
    }

    // Menampilkan konsultasi berdasarkan ID
    public ConsultationEntity getConsultationById(Long id) {
        return consultationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Konsultasi tidak ditemukan"));
    }

    // Menambahkan konsultasi
    public ConsultationEntity createConsultation(ConsultationEntity consultation) {
        return consultationRepository.save(consultation);
    }

    // Mengubah konsultasi
    public ConsultationEntity updateConsultation(Long id, ConsultationEntity consultation) {

        ConsultationEntity existingConsultation = consultationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Konsultasi tidak ditemukan"));

        existingConsultation.setCustomerName(consultation.getCustomerName());
        existingConsultation.setPhoneNumber(consultation.getPhoneNumber());
        existingConsultation.setComplaint(consultation.getComplaint());
        existingConsultation.setConsultationDate(consultation.getConsultationDate());
        existingConsultation.setStatus(consultation.getStatus());

        return consultationRepository.save(existingConsultation);
    }

    // Menghapus konsultasi
    public void deleteConsultation(Long id) {

        ConsultationEntity consultation = consultationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Konsultasi tidak ditemukan"));

        consultationRepository.delete(consultation);
    }
}
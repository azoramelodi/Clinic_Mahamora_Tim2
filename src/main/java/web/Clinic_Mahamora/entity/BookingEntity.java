package web.Clinic_Mahamora.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "booking_entity")
public class BookingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    private String phone;

    private String treatment;

    private String date;

    private String doctor;

    @Column(columnDefinition = "TEXT")
    private String message;

    private String status;

    public BookingEntity() {
    }

    public BookingEntity(Long id, String name, String email, String phone,
                         String treatment, String date, String doctor,
                         String message, String status) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.treatment = treatment;
        this.date = date;
        this.doctor = doctor;
        this.message = message;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getTreatment() {
        return treatment;
    }

    public String getDate() {
        return date;
    }

    public String getDoctor() {
        return doctor;
    }

    public String getMessage() {
        return message;
    }

    public String getStatus() {
        return status;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setTreatment(String treatment) {
        this.treatment = treatment;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setDoctor(String doctor) {
        this.doctor = doctor;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
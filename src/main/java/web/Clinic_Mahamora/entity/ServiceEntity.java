package web.Clinic_Mahamora.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class ServiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String serviceName;

    private Integer price;

    private String duration;

    private String description;

    private String image;

    private String benefit1;

    private String benefit2;

    private String benefit3;

    private String benefit4;

    private String downtime;

    private String intervalTime;

    private String skinType;

}
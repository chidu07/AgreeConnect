package in.chidu.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "farmer_expert_request")
@Data
public class FarmerExpertRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "farmer_id", nullable = false)
    private User farmer;

    private String cropType;
    private String problemDescription;
    private String soilType;
    private String irrigationType;
    private String cropStage;
    private Integer durationOfIssue;

    private String status; // PENDING, RESPONDED

    private String imageUrl;

    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.status = "PENDING";
    }
}

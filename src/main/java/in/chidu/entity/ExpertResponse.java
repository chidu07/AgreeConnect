package in.chidu.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "expert_response")
@Data
public class ExpertResponse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "request_id", nullable = false)
    private FarmerExpertRequest request;

    @ManyToOne
    @JoinColumn(name = "expert_id", nullable = false)
    private User expert;

    @Column(columnDefinition = "TEXT")
    private String solution;

    private LocalDateTime respondedAt;

    @PrePersist
    public void onRespond() {
        this.respondedAt = LocalDateTime.now();
    }
}


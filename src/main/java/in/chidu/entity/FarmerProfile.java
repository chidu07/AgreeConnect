package in.chidu.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "farmer_profile")
@Data
public class FarmerProfile {

    @Id
    private Long farmerId; // no @GeneratedValue here, will use User's id

    @OneToOne
    @MapsId
    @JoinColumn(name = "farmer_id")
    private User user;

    @Column(columnDefinition = "TEXT")
    private String address;


    @Column(length = 50)
    private String district;

    @Column(length = 50)
    private String state;

    @Column(name = "land_area")
    private Double landArea;

    @Column(name = "soil_type", length = 50)
    private String soilType;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}

package in.chidu.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class FarmerProfileRes {

    private Long farmerId;

    private String address;

    private String district;

    private String state;

    private Double landArea;

    private String soilType;

//    private LocalDateTime createdAt;
}

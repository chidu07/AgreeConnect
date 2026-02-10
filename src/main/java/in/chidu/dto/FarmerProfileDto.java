package in.chidu.dto;

import lombok.Data;

@Data
public class FarmerProfileDto {
    private Long farmerId;

    private String address;

    private String district;

    private String state;

    private Double landArea;

    private String soilType;

}

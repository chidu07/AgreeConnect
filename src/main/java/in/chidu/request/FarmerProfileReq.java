package in.chidu.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class FarmerProfileReq {
    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "District is required")
    private String district;

    @NotBlank(message = "State is required")
    private String state;

    @NotNull(message = "Land area is required")
    @Positive(message = "Land area must be greater than 0")
    private Double landArea;

    @NotBlank(message = "Soil type is required")
    private String soilType;
}

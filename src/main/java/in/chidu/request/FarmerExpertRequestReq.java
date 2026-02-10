package in.chidu.request;

import lombok.Data;

@Data
public class FarmerExpertRequestReq {
    private String cropType;
    private String problemDescription;
    private String soilType;
    private String irrigationType;
    private String cropStage;
    private Integer durationOfIssue;
    private String imageUrl;
}

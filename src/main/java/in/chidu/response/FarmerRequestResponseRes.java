package in.chidu.response;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class FarmerRequestResponseRes {

    private Long requestId;
    private String cropType;
    private String problemDescription;
    private String status;
    private String expertSolution;
    private LocalDateTime respondedAt;
}

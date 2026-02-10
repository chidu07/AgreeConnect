package in.chidu.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ExpertResponseRes {

    private Long responseId;

    private Long requestId;

    private Long expertId;
    private String expertName;

    private String solution;

    private LocalDateTime respondedAt;


}

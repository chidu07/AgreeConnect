package in.chidu.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ExpertResponseReq {
    @NotBlank(message = "Solution cannot be empty")
    private String solution;
}

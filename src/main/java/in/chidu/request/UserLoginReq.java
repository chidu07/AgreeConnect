package in.chidu.request;

import lombok.Data;

@Data
public class UserLoginReq {
    private Long mobile;
    private String password;
}

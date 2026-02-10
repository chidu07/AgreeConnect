package in.chidu.dto;

import lombok.Data;
import org.springframework.stereotype.Component;

@Data
public class UserDto {
    private String name;
    private Long mobile;
    private String password;
}

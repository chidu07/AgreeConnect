package in.chidu.response;

import lombok.Data;

@Data
public class UserLoginRes {
   private  Long mobile;
   private  String token;
   private String role;


}

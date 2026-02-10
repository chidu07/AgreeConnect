package in.chidu.iservice;

import in.chidu.dto.ExpertDto;
import in.chidu.dto.UserDto;
import in.chidu.request.ExpertLoginReq;
import in.chidu.request.UserLoginReq;
import in.chidu.response.ExpertLoginRes;
import in.chidu.response.ExpertResponse;
import in.chidu.response.UserLoginRes;

public interface UserIService {

    public UserLoginRes userLogin(UserLoginReq userdto);
    public UserDto userRegister(UserDto userdto);
    public ExpertResponse expertRegister(ExpertDto expertDto);
    public ExpertLoginRes expertLogin(ExpertLoginReq expertLoginReq);
    public UserDto findByPno(Long pno);


}

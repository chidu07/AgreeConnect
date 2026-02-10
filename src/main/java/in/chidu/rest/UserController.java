package in.chidu.rest;

import in.chidu.dto.ExpertDto;
import in.chidu.dto.UserDto;
import in.chidu.request.ExpertLoginReq;
import in.chidu.request.UserLoginReq;
import in.chidu.response.ExpertLoginRes;
import in.chidu.response.ExpertResponse;
import in.chidu.response.UserLoginRes;
import in.chidu.service.UserServiceImple;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class UserController {

    @Autowired
    private UserServiceImple userService;
    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/farmer/register")
    public ResponseEntity<?> register(@RequestBody UserDto userDto) {
//        if (userService.findByPno(userDto.getMobile())!=null) {
//            throw new RuntimeException("Mobile number already registered");
//        }

        UserDto response = userService.userRegister(userDto);

        return ResponseEntity
                .status(201)
                .body(Map.of(
                        "message", "User registered successfully",
                        "user", response
                ));
    }

    @PostMapping("/farmer/login")
    public ResponseEntity<?> login(@RequestBody UserLoginReq userDto) {
//        if (userService.findByPno(userDto.getMobile())==null) {
//            throw new RuntimeException("Mobile number not registered");
//        }

        UserLoginRes response = userService.userLogin(userDto);

        return ResponseEntity.ok(
                Map.of(
                        "message", "Login successful",
                        "data", response
                )
        );
    }
    @PostMapping("/expert/register")
    public ResponseEntity<?> expertRegister(@RequestBody ExpertDto expertDto) {
//        if (userService.findByPno(userDto.getMobile())!=null) {
//            throw new RuntimeException("Mobile number already registered");
//        }

        ExpertResponse response = userService.expertRegister(expertDto);

        return ResponseEntity
                .status(201)
                .body(Map.of(
                        "message", "Expert registered successfully",
                        "user", response
                ));
    }
    @PostMapping("/expert/login")
    public ResponseEntity<?> login(@RequestBody ExpertLoginReq expertLoginReq) {
//        if (userService.findByPno(userDto.getMobile())==null) {
//            throw new RuntimeException("Mobile number not registered");
//        }

        ExpertLoginRes response = userService.expertLogin(expertLoginReq);

        return ResponseEntity.ok(
                Map.of(
                        "message", "Login successful",
                        "data", response
                )
        );
    }
}



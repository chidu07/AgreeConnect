package in.chidu.service;

import in.chidu.dto.ExpertDto;
import in.chidu.entity.Expert;
import in.chidu.repo.ExpertRegisterRepo;
import in.chidu.request.ExpertLoginReq;
import in.chidu.request.UserLoginReq;
import in.chidu.entity.Role;
import in.chidu.entity.User;
import in.chidu.dto.UserDto;
import in.chidu.iservice.UserIService;
import in.chidu.repo.RoleRepo;
import in.chidu.repo.UserRepo;
import in.chidu.response.ExpertLoginRes;
import in.chidu.response.ExpertResponse;
import in.chidu.response.UserLoginRes;
import in.chidu.util.JwtUtil;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImple implements UserIService {
    @Autowired
    private UserRepo userRepo;

    @Autowired
    private RoleRepo roleRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private ExpertRegisterRepo expertRegisterRepo;

    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private ModelMapper mapper;

    // ================= REGISTER =================
    @Override
    public UserDto userRegister(UserDto userDto) {
        if (userRepo.findByMobile(userDto.getMobile()).isPresent()) {
            throw new RuntimeException("Mobile number already registered");
        }

        Role role = roleRepo.findByName("FARMER")
                .orElseThrow(() -> new RuntimeException("Role USER not found"));

        User user = new User();
        user.setName(userDto.getName());
        user.setMobile(userDto.getMobile());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        user.setRole(role);

        user=userRepo.save(user);

        // return DTO (no ResponseEntity)
        UserDto response = new UserDto();
        response.setName(user.getName());
        response.setMobile(user.getMobile());

        return response;
    }

    @Override
    public ExpertResponse expertRegister(ExpertDto expertDto) {

//        Expert e=expertRegisterRepo.findByMail(expertDto.getMail()).get();
//        if (e!=null) {
//            throw new RuntimeException("Email already registered");
//        }
        if (expertRegisterRepo.findByMail(expertDto.getMail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        Role role = roleRepo.findByName("EXPERT")
                .orElseThrow(() -> new RuntimeException("Role expert not found"));

        Expert expert = new Expert();
        expert.setName(expertDto.getName());
        expert.setMail(expertDto.getMail());
        expert.setPassword(passwordEncoder.encode(expertDto.getPassword()));
        expert.setRole(role);

        expert=expertRegisterRepo.save(expert);

        // return DTO (no ResponseEntity)
        ExpertResponse response = new ExpertResponse();
        response.setName(expert.getName());
        response.setMail(expert.getMail());

//        return response;
        return response;
    }

    @Override
    public ExpertLoginRes expertLogin(ExpertLoginReq expertLoginReq) {
//        authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(
//                        expertLoginReq.getMail(),
//                        expertLoginReq.getPassword()
//                )
//        );

        Expert expert = expertRegisterRepo.findByMail(expertLoginReq.getMail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtUtil.generateToken(
                expert.getMail(),
                expert.getRole().getName()
        );

        ExpertLoginRes response = new ExpertLoginRes();
        response.setMail(expert.getMail());
        response.setToken(token);
        response.setRole(expert.getRole().getName());
        return response;
    }

    @Override
    public UserDto findByPno(Long pno) {
        User user=userRepo.findByMobile(pno).get();
        return mapper.map(user,UserDto.class);
    }

//    public ExpertResponse findByMail(String mail) {
//        Expert ex =expertRegisterRepo.findByMail(mail).get();
//
//        ExpertResponse response=new ExpertResponse();
//        response.setName(ex.getName());
//        response.setMail(ex.getMail());
////        return mapper.map(ex,UserDto.class);
//        return response;
//    }

    // ================= LOGIN =================
    @Override
    public UserLoginRes userLogin(UserLoginReq userDto) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        userDto.getMobile().toString(),
                        userDto.getPassword()
                )
        );

        User user = userRepo.findByMobile(userDto.getMobile())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtUtil.generateToken(
                user.getMobile().toString(),
                user.getRole().getName()
        );

        UserLoginRes response = new UserLoginRes();
        response.setMobile(user.getMobile());
        response.setToken(token);
        response.setRole(user.getRole().getName());

        return response;
    }
}

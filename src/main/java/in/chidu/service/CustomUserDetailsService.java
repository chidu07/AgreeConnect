package in.chidu.service;

import in.chidu.entity.User;
import in.chidu.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String mobile)
            throws UsernameNotFoundException {

        User user = userRepo.findByMobile(Long.parseLong(mobile))
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found with mobile: " + mobile));

        return new CustomUserDetails(user);
    }
}

package in.chidu.repo;

import in.chidu.entity.Expert;
import in.chidu.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ExpertRegisterRepo extends JpaRepository<Expert,Long> {
    Optional<Expert> findByMail(String mail);
}

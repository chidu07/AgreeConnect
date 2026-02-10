package in.chidu.repo;

import in.chidu.entity.FarmerProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FarmerRepo extends JpaRepository<FarmerProfile,Integer> {
    Optional<FarmerProfile> findByUserId(Long userId);
}

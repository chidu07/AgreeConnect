package in.chidu.repo;

import in.chidu.entity.FarmerExpertRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FarmerExpertRequestRepo extends JpaRepository<FarmerExpertRequest,Long> {
    List<FarmerExpertRequest> findByFarmerId(Long farmerId);

}

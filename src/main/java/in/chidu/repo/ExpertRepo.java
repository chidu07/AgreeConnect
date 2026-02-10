package in.chidu.repo;

import in.chidu.entity.ExpertResponse;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpertRepo extends JpaRepository<ExpertResponse,Long> {
    boolean existsByRequestId(Long requestId);
}

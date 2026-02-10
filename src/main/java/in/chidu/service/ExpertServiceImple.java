package in.chidu.service;

import in.chidu.entity.ExpertResponse;
import in.chidu.entity.FarmerExpertRequest;
import in.chidu.entity.User;
import in.chidu.iservice.ExpertIService;
import in.chidu.mapper.ExpertResponseMapper;
import in.chidu.repo.ExpertRepo;
import in.chidu.repo.FarmerExpertRequestRepo;
import in.chidu.request.ExpertResponseReq;
import in.chidu.response.ExpertResponseRes;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ExpertServiceImple implements ExpertIService
{
    @Autowired
    private FarmerExpertRequestRepo farmerExpertRequestRepo;

    @Autowired
    private ExpertRepo expertResponseRepo;

    @Autowired
    private ExpertResponseMapper mapper;

    @Autowired
    private EntityManager entityManager;


    public ExpertResponseRes createResponse(
            Long requestId,
            ExpertResponseReq req,
            CustomUserDetails userDetails) {

        // 1️⃣ Logged-in expert (managed entity)
        User expert = entityManager.getReference(
                User.class,
                userDetails.getUser().getId()
        );

        // 2️⃣ Fetch farmer request
        FarmerExpertRequest request =
                farmerExpertRequestRepo.findById(requestId)
                        .orElseThrow(() ->
                                new RuntimeException("Farmer request not found"));

        // 3️⃣ Prevent duplicate responses
        if (expertResponseRepo.existsByRequestId(requestId)) {
            throw new RuntimeException("Response already submitted for this request");
        }

        // 4️⃣ Create response
        ExpertResponse response = new ExpertResponse();
        response.setRequest(request);
        response.setExpert(expert);
        response.setSolution(req.getSolution());

        ExpertResponse saved = expertResponseRepo.save(response);

        // 5️⃣ Update request status
        request.setStatus("RESPONDED");
        farmerExpertRequestRepo.save(request);

        // 6️⃣ Return DTO

        return mapper.toDto(saved);
    }
}

package in.chidu.iservice;

import in.chidu.request.ExpertResponseReq;
import in.chidu.response.ExpertResponseRes;
import in.chidu.service.CustomUserDetails;

public interface ExpertIService {

    ExpertResponseRes createResponse(
            Long requestId,
            ExpertResponseReq req,
            CustomUserDetails userDetails
    );

}

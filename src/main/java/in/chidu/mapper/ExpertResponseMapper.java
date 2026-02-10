package in.chidu.mapper;

import in.chidu.entity.ExpertResponse;
import in.chidu.response.ExpertResponseRes;
import org.springframework.stereotype.Component;

@Component
public class ExpertResponseMapper {
    public ExpertResponseRes toDto(ExpertResponse response) {

        ExpertResponseRes res = new ExpertResponseRes();

        res.setResponseId(response.getId());
        res.setRequestId(response.getRequest().getId());
        res.setExpertId(response.getExpert().getId());
        res.setExpertName(response.getExpert().getName());
        res.setSolution(response.getSolution());
        res.setRespondedAt(response.getRespondedAt());

        return res;
    }
}

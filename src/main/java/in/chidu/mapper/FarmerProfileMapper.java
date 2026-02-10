package in.chidu.mapper;

import in.chidu.entity.FarmerProfile;
import in.chidu.response.FarmerProfileRes;
import org.springframework.stereotype.Component;

@Component
public class FarmerProfileMapper {

    public FarmerProfileRes toResponse(FarmerProfile farmerProfile){
        FarmerProfileRes res=new FarmerProfileRes();
        res.setFarmerId(farmerProfile.getFarmerId());
        res.setAddress(farmerProfile.getAddress());
        res.setState(farmerProfile.getState());
        res.setDistrict(farmerProfile.getDistrict());
        res.setSoilType(farmerProfile.getSoilType());
        res.setLandArea(farmerProfile.getLandArea());

        return res;
    }
}

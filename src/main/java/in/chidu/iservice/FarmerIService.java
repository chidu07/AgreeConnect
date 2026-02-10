package in.chidu.iservice;

import in.chidu.entity.FarmerExpertRequest;
import in.chidu.entity.User;
import in.chidu.request.FarmerExpertRequestReq;
import in.chidu.request.FarmerProfileReq;
import in.chidu.request.ProductRequest;
import in.chidu.request.UpdateProductRequest;
import in.chidu.response.FarmerProfileRes;
import in.chidu.response.ProductResponse;
import in.chidu.service.CustomUserDetails;

import java.util.List;

public interface FarmerIService {

    FarmerProfileRes createProfile(FarmerProfileReq farmerProfileReq, CustomUserDetails customUserDetails);
    FarmerProfileRes getProfile(Long fid);
    FarmerProfileRes updateProfile(FarmerProfileReq farmerProfileReq,CustomUserDetails customUserDetails);

    void createRequest(FarmerExpertRequestReq req,CustomUserDetails customUserDetails);
    public List<FarmerExpertRequest> getFarmerRequests(Long farmerId);


    ProductResponse addProduct(ProductRequest productRequest,CustomUserDetails customUserDetails);
    ProductResponse updateProduct(UpdateProductRequest productRequest, CustomUserDetails userDetails);
    ProductResponse getByProductId(Long id,CustomUserDetails userDetails);
    ProductResponse deleteProduct(Long id,CustomUserDetails userDetails);




}

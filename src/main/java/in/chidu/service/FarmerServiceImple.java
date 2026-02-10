package in.chidu.service;

import in.chidu.entity.*;
import in.chidu.iservice.FarmerIService;
import in.chidu.mapper.FarmerProductMapper;
import in.chidu.mapper.FarmerProfileMapper;
import in.chidu.repo.FarmerExpertRequestRepo;
import in.chidu.repo.FarmerRepo;
import in.chidu.repo.ProductRepo;
import in.chidu.request.FarmerExpertRequestReq;
import in.chidu.request.FarmerProfileReq;
import in.chidu.request.ProductRequest;
import in.chidu.request.UpdateProductRequest;
import in.chidu.response.FarmerProfileRes;
import in.chidu.response.ProductResponse;
import jakarta.persistence.EntityManager;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FarmerServiceImple implements FarmerIService {
    @Autowired
    FarmerRepo farmerRepo;

    @Autowired
    FarmerExpertRequestRepo farmerExpertRequestRepo;

    @Autowired
    private ModelMapper mapper;

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private FarmerProfileMapper farmerProfileMapper;

    @Autowired
    private FarmerProductMapper productMapper;

    @Autowired
    private EntityManager entityManager;
    @Override
    public FarmerProfileRes createProfile(FarmerProfileReq req, CustomUserDetails customUserDetails) {

        User user = customUserDetails.getUser();

        if (farmerRepo.findByUserId(user.getId()).isPresent()) {
            throw new RuntimeException("Farmer profile already exists");
        }

        // Get a managed reference to user
        // 🔹 Get a reference to the existing User from the database using its ID
//    - user.getId() is the primary key of the existing user
//    - entityManager.getReference() returns a **managed proxy object** of User
//    - It does NOT immediately fetch the full entity from the database (lazy loading)
//    - This proxy is enough for JPA to set the relationship in FarmerProfile
//    - Using this avoids the "detached entity passed to persist" error when saving a new FarmerProfile
        User managedUser = entityManager.getReference(User.class, user.getId());

        FarmerProfile profile = new FarmerProfile();
        // 🔹 Set the managed User to FarmerProfile
//    - Now the FarmerProfile references a User that JPA knows is already in the database
//    - When we save the profile, JPA will only insert the FarmerProfile, not the User
        profile.setUser(managedUser);
        profile.setAddress(req.getAddress());
        profile.setDistrict(req.getDistrict());
        profile.setState(req.getState());
        profile.setLandArea(req.getLandArea());
        profile.setSoilType(req.getSoilType());

        FarmerProfile saved = farmerRepo.save(profile);

        return farmerProfileMapper.toResponse(profile);
    }

//    private FarmerProfileRes mapToResponse(FarmerProfile profile) {
//        FarmerProfileRes res = new FarmerProfileRes();
//        res.setFarmerId(profile.getUser().getId());
//        res.setAddress(profile.getAddress());
//        res.setDistrict(profile.getDistrict());
//        res.setState(profile.getState());
//        res.setLandArea(profile.getLandArea());
//        res.setSoilType(profile.getSoilType());
////        res.setCreatedAt(profile.getCreatedAt());
//        return res;
//    }

    @Override
    public FarmerProfileRes getProfile(Long userId) {

        FarmerProfile farmerProfile = farmerRepo.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Farmer profile not found"));

        return farmerProfileMapper.toResponse(farmerProfile);
    }


    @Override
    public FarmerProfileRes updateProfile(
            FarmerProfileReq req,
            CustomUserDetails customUserDetails) {

        Long userId = customUserDetails.getUser().getId();

        FarmerProfile profile = farmerRepo.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Farmer profile not found"));

        // 🔄 Update fields
        profile.setAddress(req.getAddress());
        profile.setDistrict(req.getDistrict());
        profile.setState(req.getState());
        profile.setLandArea(req.getLandArea());
        profile.setSoilType(req.getSoilType());

        FarmerProfile updated = farmerRepo.save(profile);

        return farmerProfileMapper.toResponse(updated);
    }


    @Override
    public void createRequest(FarmerExpertRequestReq req,
                              CustomUserDetails userDetails) {

        User farmer = entityManager.getReference(
                User.class,
                userDetails.getUser().getId()
        );

        FarmerExpertRequest request = new FarmerExpertRequest();
        request.setFarmer(farmer);
        request.setCropType(req.getCropType());
        request.setProblemDescription(req.getProblemDescription());
        request.setSoilType(req.getSoilType());
        request.setIrrigationType(req.getIrrigationType());
        request.setCropStage(req.getCropStage());
        request.setDurationOfIssue(req.getDurationOfIssue());
        request.setImageUrl(req.getImageUrl());
        farmerExpertRequestRepo.save(request);
    }

    public List<FarmerExpertRequest> getFarmerRequests(Long farmerId) {
        return farmerExpertRequestRepo.findByFarmerId(farmerId);
    }

    @Override
    public ProductResponse addProduct(ProductRequest productRequest,CustomUserDetails customUserDetails) {
        User user = customUserDetails.getUser();
        User managedUser = entityManager.getReference(User.class, user.getId());

        Product product=new Product();
        product.setProductName(productRequest.getProductName());
        product.setCategory(productRequest.getCategory());
        product.setQuantityAvailable(productRequest.getQuantityAvailable());
        product.setUnit(productRequest.getUnit());
        product.setPricePerUnit(productRequest.getPricePerUnit());
        product.setImageUrl(productRequest.getImageUrl());
        product.setDescription(productRequest.getDescription());

// important
        product.setFarmer(managedUser);
      Product p = productRepo.save(product);

//      ProductResponse res=new ProductResponse();
//        res.setProductId(p.getId());
//        res.setProductName(p.getProductName());
//        res.setCategory(p.getCategory());
//        res.setUnit(p.getUnit());
//        res.setPricePerUnit(p.getPricePerUnit());
//        res.setImageUrl(p.getImageUrl());
//        res.setDescription(p.getDescription());
//        res.setStatus(p.getStatus());
//        res.setCreatedAt(p.getCreatedAt());

        return productMapper.toDto(p);




    }

    @Override
    public ProductResponse updateProduct(UpdateProductRequest request, CustomUserDetails userDetails) {

        User loggedInUser = userDetails.getUser();

        Product product = productRepo.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // 🔐 OWNERSHIP CHECK
//        checkOwnership(product, loggedInUser);

        product.setProductName(request.getProductName());
        product.setCategory(request.getCategory());
        product.setUnit(request.getUnit());
        product.setPricePerUnit(request.getPricePerUnit());
        product.setQuantityAvailable(request.getQuantityAvailable());
        product.setImageUrl(request.getImageUrl());
        product.setDescription(request.getDescription());

        Product updated = productRepo.save(product);
        return productMapper.toDto(updated);
    }


    @Override
    public ProductResponse getByProductId(Long id, CustomUserDetails userDetails) {

        User loggedInUser = userDetails.getUser();

        Product product = productRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // 🔐 OWNERSHIP CHECK
//        checkOwnership(product, loggedInUser);

        return productMapper.toDto(product);
    }


    @Override
    public ProductResponse deleteProduct(Long id, CustomUserDetails userDetails) {

        User loggedInUser = userDetails.getUser();

        Product product = productRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // 🔐 OWNERSHIP CHECK
//        checkOwnership(product, loggedInUser);

        product.setStatus(ProductStatus
                .SOLD_OUT);

        Product deleted = productRepo.save(product);
        return productMapper.toDto(deleted);
    }


}

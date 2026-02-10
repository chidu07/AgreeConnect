package in.chidu.mapper;

import in.chidu.entity.Product;
import in.chidu.response.ProductResponse;
import org.springframework.stereotype.Component;

@Component
public class FarmerProductMapper {

//    public Product toEntity(ProductResponse productResponse){
//
//    }

    public ProductResponse toDto(Product p){
        ProductResponse res=new ProductResponse();
        res.setProductId(p.getId());
        res.setProductName(p.getProductName());
        res.setCategory(p.getCategory());
        res.setUnit(p.getUnit());
        res.setPricePerUnit(p.getPricePerUnit());
        res.setQuantityAvailable(p.getQuantityAvailable());
        res.setImageUrl(p.getImageUrl());
        res.setDescription(p.getDescription());
        res.setStatus(p.getStatus());
        res.setCreatedAt(p.getCreatedAt());

        return res;
    }
}

package in.chidu.request;

import lombok.Data;

@Data
public class UpdateProductRequest {
    private Long productId;
    private String productName;
    private String category;
    private String unit;          // KG, Quintal
    private Double pricePerUnit;
    private Double quantityAvailable;
    private String imageUrl;
    private String description;


}

package in.chidu.response;

import in.chidu.entity.ProductStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProductResponse {

    private Long productId;

    private String productName;
    private String category;

    private String unit;          // KG, Quintal
    private Double pricePerUnit;

    private String imageUrl;
    private String description;
    private Double quantityAvailable;

    private ProductStatus status;        // AVAILABLE, SOLD_OUT

    private LocalDateTime createdAt;
}

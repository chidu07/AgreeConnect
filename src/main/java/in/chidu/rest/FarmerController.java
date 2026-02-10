package in.chidu.rest;

import in.chidu.entity.User;
import in.chidu.iservice.FarmerIService;
import in.chidu.request.FarmerExpertRequestReq;
import in.chidu.request.FarmerProfileReq;
import in.chidu.request.ProductRequest;
import in.chidu.request.UpdateProductRequest;
import in.chidu.response.FarmerProfileRes;
import in.chidu.response.ProductResponse;
import in.chidu.service.CustomUserDetails;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/farmer")
public class FarmerController {

	@Autowired
	private FarmerIService farmerService;

	@PostMapping("/profile")
	public ResponseEntity<?> createProfile(@RequestBody @Valid FarmerProfileReq req,
			@AuthenticationPrincipal CustomUserDetails customUserDetails) {

		FarmerProfileRes res = farmerService.createProfile(req, customUserDetails);
//        return ResponseEntity.status(HttpStatus.CREATED).body(res);
		return new ResponseEntity<>(res, HttpStatus.CREATED);
	}

	@GetMapping("/profile1")
	public ResponseEntity<FarmerProfileRes> getProfile(@AuthenticationPrincipal CustomUserDetails customUserDetails) {
		User user = customUserDetails.getUser();

		FarmerProfileRes res = farmerService.getProfile(user.getId());
		return ResponseEntity.ok(res);
	}

	@PutMapping("/profile/update")
	public ResponseEntity<FarmerProfileRes> updateProfile(@RequestBody @Valid FarmerProfileReq req,
			@AuthenticationPrincipal CustomUserDetails customUserDetails) {

		FarmerProfileRes res = farmerService.updateProfile(req, customUserDetails);

		return ResponseEntity.ok(res);
	}

	@PostMapping("/expert/request")
	public ResponseEntity<?> createRequest(@RequestBody FarmerExpertRequestReq req,
			@AuthenticationPrincipal CustomUserDetails userDetails) {

		farmerService.createRequest(req, userDetails);
		return ResponseEntity.ok("Request sent to expert");
	}

	@GetMapping("/expert/requests")
	public ResponseEntity<?> getMyRequests(@AuthenticationPrincipal CustomUserDetails userDetails) {

		return ResponseEntity.ok(farmerService.getFarmerRequests(userDetails.getUser().getId()));
	}

	@PostMapping("/farmer/product")
	@PreAuthorize("hasRole('FARMER')")
	public ResponseEntity<?> addProduct(@Valid @RequestBody ProductRequest productRequest,
			@AuthenticationPrincipal CustomUserDetails userDetails) {
		ProductResponse res = farmerService.addProduct(productRequest, userDetails);
		return new ResponseEntity<>(res, HttpStatus.CREATED);

	}

	@PutMapping("/product/update")
	@PreAuthorize("hasRole('FARMER')")
	public ResponseEntity<ProductResponse> updateProduct(@RequestBody UpdateProductRequest request,
			@AuthenticationPrincipal CustomUserDetails userDetails) {

		return ResponseEntity.ok(farmerService.updateProduct(request, userDetails));
	}

	// GET PRODUCT BY ID
	@GetMapping("/product/{id}")
	@PreAuthorize("hasRole('FARMER')")
	public ResponseEntity<ProductResponse> getProductById(@PathVariable Long id,
			@AuthenticationPrincipal CustomUserDetails userDetails) {

		return ResponseEntity.ok(farmerService.getByProductId(id, userDetails));
	}

	// DELETE PRODUCT
	@DeleteMapping("/product/delete/{id}")
	@PreAuthorize("hasRole('FARMER')")
	public ResponseEntity<ProductResponse> deleteProduct(@PathVariable Long id,
			@AuthenticationPrincipal CustomUserDetails userDetails) {

		return ResponseEntity.ok(farmerService.deleteProduct(id, userDetails));
	}

}

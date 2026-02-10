package in.chidu.rest;

import in.chidu.iservice.ExpertIService;
import in.chidu.request.ExpertResponseReq;
import in.chidu.response.ExpertResponseRes;

import in.chidu.service.CustomUserDetails;
import in.chidu.service.ExpertServiceImple;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/expert")
public class ExpertController {

    @Autowired
    private ExpertIService expertService;

    @PostMapping("/requests/{requestId}/response")
    @PreAuthorize("hasRole('EXPERT')")
    public ResponseEntity<ExpertResponseRes> createResponse(
            @PathVariable Long requestId,
            @Valid @RequestBody ExpertResponseReq req,
            @AuthenticationPrincipal CustomUserDetails userDetails) {

        ExpertResponseRes res =
                expertService.createResponse(requestId, req, userDetails);

        return ResponseEntity.ok(res);
    }
}

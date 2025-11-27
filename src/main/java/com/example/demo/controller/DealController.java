package com.example.demo.controller;

import com.example.demo.dto.DealRequest;
import com.example.demo.entity.Deal;
import com.example.demo.exception.DuplicateDealException;
import com.example.demo.service.DealService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/deals")
public class DealController {
    
    private static final Logger logger = LoggerFactory.getLogger(DealController.class);
    
    @Autowired
    private DealService dealService;
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createDeal(@Valid @RequestBody DealRequest dealRequest, 
                                                         BindingResult bindingResult) {
        Map<String, Object> response = new HashMap<>();
        
        if (bindingResult.hasErrors()) {
            logger.warn("Validation errors for deal: {}", dealRequest.getDealUniqueId());
            response.put("success", false);
            response.put("message", "Validation failed");
            response.put("errors", bindingResult.getAllErrors());
            return ResponseEntity.badRequest().body(response);
        }
        
        try {
            Deal savedDeal = dealService.saveDeal(dealRequest);
            response.put("success", true);
            response.put("message", "Deal created successfully");
            response.put("dealId", savedDeal.getId());
            response.put("dealUniqueId", savedDeal.getDealUniqueId());
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
            
        } catch (DuplicateDealException e) {
            logger.error("Duplicate deal error: {}", e.getMessage());
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
            
        } catch (Exception e) {
            logger.error("Unexpected error processing deal: {}", e.getMessage(), e);
            response.put("success", false);
            response.put("message", "Internal server error");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
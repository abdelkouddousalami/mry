package com.example.demo.controller;

import com.example.demo.dto.DealRequest;
import com.example.demo.entity.Deal;
import com.example.demo.exception.DuplicateDealException;
import com.example.demo.service.DealService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DealControllerTest {

    @Mock
    private DealService dealService;

    @Mock
    private BindingResult bindingResult;

    @InjectMocks
    private DealController dealController;

    @Test
    void createDeal_Success() {
        // Given
        DealRequest request = new DealRequest("DEAL001", "USD", "EUR", 
                                            LocalDateTime.now(), new BigDecimal("1000.50"));
        Deal savedDeal = new Deal();
        savedDeal.setId(1L);
        savedDeal.setDealUniqueId("DEAL001");
        
        when(bindingResult.hasErrors()).thenReturn(false);
        when(dealService.saveDeal(any(DealRequest.class))).thenReturn(savedDeal);

        // When
        ResponseEntity<Map<String, Object>> response = dealController.createDeal(request, bindingResult);

        // Then
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertTrue((Boolean) response.getBody().get("success"));
        assertEquals("DEAL001", response.getBody().get("dealUniqueId"));
    }

    @Test
    void createDeal_ValidationError() {
        // Given
        DealRequest request = new DealRequest("", "", "", null, null);
        when(bindingResult.hasErrors()).thenReturn(true);

        // When
        ResponseEntity<Map<String, Object>> response = dealController.createDeal(request, bindingResult);

        // Then
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertFalse((Boolean) response.getBody().get("success"));
    }

    @Test
    void createDeal_DuplicateError() {
        // Given
        DealRequest request = new DealRequest("DEAL001", "USD", "EUR", 
                                            LocalDateTime.now(), new BigDecimal("1000.50"));
        
        when(bindingResult.hasErrors()).thenReturn(false);
        when(dealService.saveDeal(any(DealRequest.class)))
                .thenThrow(new DuplicateDealException("Deal already exists"));

        // When
        ResponseEntity<Map<String, Object>> response = dealController.createDeal(request, bindingResult);

        // Then
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertFalse((Boolean) response.getBody().get("success"));
    }
}
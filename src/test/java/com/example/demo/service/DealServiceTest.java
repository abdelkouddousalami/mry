package com.example.demo.service;

import com.example.demo.dto.DealRequest;
import com.example.demo.entity.Deal;
import com.example.demo.exception.DuplicateDealException;
import com.example.demo.repository.DealRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DealServiceTest {

    @Mock
    private DealRepository dealRepository;

    @InjectMocks
    private DealService dealService;

    private DealRequest dealRequest;

    @BeforeEach
    void setUp() {
        dealRequest = new DealRequest("DEAL001", "USD", "EUR", 
                                    LocalDateTime.now(), new BigDecimal("1000.50"));
    }

    @Test
    void saveDeal_Success() {
        // Given
        when(dealRepository.existsByDealUniqueId(anyString())).thenReturn(false);
        when(dealRepository.save(any(Deal.class))).thenReturn(new Deal());

        // When
        Deal result = dealService.saveDeal(dealRequest);

        // Then
        assertNotNull(result);
        verify(dealRepository).existsByDealUniqueId("DEAL001");
        verify(dealRepository).save(any(Deal.class));
    }

    @Test
    void saveDeal_DuplicateThrowsException() {
        // Given
        when(dealRepository.existsByDealUniqueId(anyString())).thenReturn(true);

        // When & Then
        assertThrows(DuplicateDealException.class, () -> dealService.saveDeal(dealRequest));
        verify(dealRepository).existsByDealUniqueId("DEAL001");
        verify(dealRepository, never()).save(any(Deal.class));
    }

    @Test
    void saveDeal_CurrencyCodesUppercase() {
        // Given
        dealRequest.setFromCurrency("usd");
        dealRequest.setToCurrency("eur");
        when(dealRepository.existsByDealUniqueId(anyString())).thenReturn(false);
        when(dealRepository.save(any(Deal.class))).thenAnswer(invocation -> {
            Deal deal = invocation.getArgument(0);
            assertEquals("USD", deal.getFromCurrency());
            assertEquals("EUR", deal.getToCurrency());
            return deal;
        });

        // When
        dealService.saveDeal(dealRequest);

        // Then
        verify(dealRepository).save(any(Deal.class));
    }
}
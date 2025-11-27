package com.example.demo.repository;

import com.example.demo.entity.Deal;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class DealRepositoryTest {

    @Test
    void dealEntity_CreatesCorrectly() {
        // Given
        Deal deal = new Deal("DEAL001", "USD", "EUR", LocalDateTime.now(), new BigDecimal("1000.50"));

        // When & Then
        assertNotNull(deal);
        assertEquals("DEAL001", deal.getDealUniqueId());
        assertEquals("USD", deal.getFromCurrency());
        assertEquals("EUR", deal.getToCurrency());
        assertEquals(new BigDecimal("1000.50"), deal.getDealAmount());
    }

    @Test
    void dealEntity_ValidatesCorrectly() {
        // Given
        Deal deal = new Deal();
        deal.setDealUniqueId("DEAL002");
        deal.setFromCurrency("GBP");
        deal.setToCurrency("JPY");
        deal.setDealTimestamp(LocalDateTime.now());
        deal.setDealAmount(new BigDecimal("500.25"));

        // When & Then
        assertNotNull(deal.getDealUniqueId());
        assertEquals("GBP", deal.getFromCurrency());
        assertEquals("JPY", deal.getToCurrency());
        assertNotNull(deal.getDealTimestamp());
        assertEquals(new BigDecimal("500.25"), deal.getDealAmount());
    }
}
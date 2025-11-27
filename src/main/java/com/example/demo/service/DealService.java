package com.example.demo.service;

import com.example.demo.dto.DealRequest;
import com.example.demo.entity.Deal;
import com.example.demo.exception.DuplicateDealException;
import com.example.demo.repository.DealRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DealService {
    
    private static final Logger logger = LoggerFactory.getLogger(DealService.class);
    
    @Autowired
    private DealRepository dealRepository;
    
    @Transactional
    public Deal saveDeal(DealRequest dealRequest) {
        logger.info("Processing deal with ID: {}", dealRequest.getDealUniqueId());
        
        // Check for duplicate
        if (dealRepository.existsByDealUniqueId(dealRequest.getDealUniqueId())) {
            logger.warn("Duplicate deal detected with ID: {}", dealRequest.getDealUniqueId());
            throw new DuplicateDealException("Deal with ID " + dealRequest.getDealUniqueId() + " already exists");
        }
        
        // Convert DTO to Entity
        Deal deal = new Deal(
            dealRequest.getDealUniqueId(),
            dealRequest.getFromCurrency().toUpperCase(),
            dealRequest.getToCurrency().toUpperCase(),
            dealRequest.getDealTimestamp(),
            dealRequest.getDealAmount()
        );
        
        Deal savedDeal = dealRepository.save(deal);
        logger.info("Deal saved successfully with ID: {}", savedDeal.getDealUniqueId());
        
        return savedDeal;
    }
}
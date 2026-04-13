package com.codegym.cinemapromotion.service.impl;

import com.codegym.cinemapromotion.entity.Promotion;
import com.codegym.cinemapromotion.repository.PromotionRepository;
import com.codegym.cinemapromotion.service.PromotionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PromotionServiceImpl implements PromotionService {

    @Autowired
    private PromotionRepository promotionRepository;

    @Override
    public List<Promotion> findAll() {
        return promotionRepository.findAll();
    }

    @Override
    public Optional<Promotion> findById(Long id) {
        return promotionRepository.findById(id);
    }

    @Override
    public void save(Promotion promotion) {
        promotionRepository.save(promotion);
    }

    @Override
    public void deleteById(Long id) {
        promotionRepository.deleteById(id);
    }

    @Override
    public List<Promotion> search(Double discount, LocalDate startDate, LocalDate endDate) {
        if (discount == null && startDate == null && endDate == null) {
            return promotionRepository.findAll();
        }
        return promotionRepository.searchPromotions(discount, startDate, endDate);
    }
}

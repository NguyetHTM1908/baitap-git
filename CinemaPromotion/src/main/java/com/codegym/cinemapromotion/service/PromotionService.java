package com.codegym.cinemapromotion.service;

import com.codegym.cinemapromotion.entity.Promotion;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PromotionService {
    List<Promotion> findAll();
    Optional<Promotion> findById(Long id);
    void save(Promotion promotion);
    void deleteById(Long id);
    List<Promotion> search(Double discount, LocalDate startDate, LocalDate endDate);
}

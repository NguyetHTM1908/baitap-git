package com.codegym.cinemapromotion.controller;

import com.codegym.cinemapromotion.entity.Promotion;
import com.codegym.cinemapromotion.service.PromotionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/promotions")
public class PromotionController {

    @Autowired
    private PromotionService promotionService;

    @GetMapping
    public String listPromotions(
            @RequestParam(required = false) Double discount,
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate,
            Model model) {
        
        List<Promotion> promotions = promotionService.search(discount, startDate, endDate);
        model.addAttribute("promotions", promotions);
        model.addAttribute("discount", discount);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);
        return "promotion/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("promotion", new Promotion());
        return "promotion/create";
    }

    @PostMapping("/create")
    public String createPromotion(@Valid @ModelAttribute("promotion") Promotion promotion, 
                                  BindingResult bindingResult, 
                                  RedirectAttributes redirectAttributes) {
        
        // Custom validations
        if (promotion.getStartDate() != null && !promotion.getStartDate().isAfter(LocalDate.now())) {
            bindingResult.rejectValue("startDate", "error.promotion", "Thời gian bắt đầu phải lớn hơn thời gian hiện tại");
        }
        
        if (promotion.getStartDate() != null && promotion.getEndDate() != null) {
            if (!promotion.getEndDate().isAfter(promotion.getStartDate())) {
                bindingResult.rejectValue("endDate", "error.promotion", "Thời gian kết thúc phải lớn hơn thời gian bắt đầu ít nhất 1 ngày");
            }
        }
        
        if (bindingResult.hasErrors()) {
            return "promotion/create";
        }
        
        promotionService.save(promotion);
        redirectAttributes.addFlashAttribute("successMessage", "Thêm mới khuyến mãi thành công!");
        return "redirect:/promotions";
    }

    @PostMapping("/delete/{id}")
    public String deletePromotion(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        promotionService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Xóa khuyến mãi thành công!");
        return "redirect:/promotions";
    }
}

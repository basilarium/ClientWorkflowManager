package com.workflow.controller;

import com.workflow.model.Commission;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

import java.util.List;
import java.util.ArrayList;

@Controller
public class DashboardController {

    private final List<Commission> commissionList = new ArrayList<>(); // temporary acting as a database

    // MAIN DASHBOARD VIEW
    @GetMapping("/")
    public String viewDashboard(Model model) {
        model.addAttribute("commissions", commissionList); 
        return "dashboard";
    }

    // COMMISSION ORDER FORM
    @GetMapping("/commissions/new")
    public String showOrderForm(Model model) {
        model.addAttribute("commission", new Commission());
        return "order-form";
    }

    // FORM SUBMISSION HANDLER
    @PostMapping("/commissions")
    public String createCommission(@Valid @ModelAttribute("commission") Commission commission, 
                                   BindingResult bindingResult, Model model) {
        // If validation fails, reload the form
        if (bindingResult.hasErrors()) {
            return "order-form";
        }
        // otherwise, add to list and redirect to dashboard
        commissionList.add(commission);
        return "redirect:/";

    }
}
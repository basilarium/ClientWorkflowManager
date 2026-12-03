package com.workflow.controller;

import com.workflow.model.Commission;
import com.workflow.model.Stage;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.ArrayList;

@Controller
public class DashboardController {

    private final List<Commission> commissionList = new ArrayList<>(); // temporary acting as a database
        private long nextId = 1; // gives each commission a unique number

    // MAIN - HOME PAGE
    @GetMapping("/")
    public String home() {
        return "home";
    }

    // CLIENT - DASHBOARD
        @GetMapping("/client")
    public String viewClient(Model model) {
        model.addAttribute("commissions", commissionList);
        return "client";
    }

    // PROVIDER - DASHBOARD
        @GetMapping("/provider")
    public String viewProvider(Model model) {
        model.addAttribute("commissions", commissionList);
        model.addAttribute("stages", Stage.values());
        return "provider";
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
        // otherwise, add to list, give ID, and redirect
        commission.setId(nextId++);
        commission.setPrice(null); // provider sets this 
        commission.setCurrentStage(Stage.REQUESTED);
        commission.setDepositVerified(false);
        commission.setArchived(false);
        commissionList.add(commission);
        return "redirect:/client";

    }

    // PROVIDER - UPDATE PRICE
    @PostMapping("/price")
    public String savePrice(@RequestParam("id") Long id, @RequestParam("price") Double price) {
        Commission c = findById(id);
        if (c != null) {
            c.setPrice(price);
        }
        return "redirect:/provider";
    }

    // PROVIDER - UPDATE STAGE
    @PostMapping("/stage")
    public String saveStage(@RequestParam("id") Long id, @RequestParam("stage") Stage stage) {
        Commission c = findById(id);
        if (c != null) {
            c.setCurrentStage(stage);
        }
        return "redirect:/provider";
    }

        // PROVIDER - ARCHIVE
    @PostMapping("/archive")
    public String archiveOrder(@RequestParam("id") Long id) {
        Commission c = findById(id);
        if (c != null) {
            c.setArchived(true);
        }
        return "redirect:/provider";
    }

        // PROVIDER - DELETE
    @PostMapping("/delete")
    public String deleteOrder(@RequestParam("id") Long id) {
        commissionList.remove(findById(id));
        return "redirect:/provider";
    }
<<<<<<< HEAD
=======

>>>>>>> add-styling
    // HELPER METHOD - FIND COMMISSION BY ID
        private Commission findById(Long id) {
        for (Commission c : commissionList) {
            if (id.equals(c.getId())) {
                return c;
            }
        }
        return null;
    }
}
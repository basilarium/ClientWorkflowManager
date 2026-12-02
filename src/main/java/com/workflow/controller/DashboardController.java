package client-workspace.src.main.java.com.workflow.controller;
package com.example.workflow.controller;

import com.example.workflow.model.Commission;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class DashboardController {


    // MAIN DASHBOARD VIEW !
    @GetMapping("/")
    public String viewDashboard(Model model) {
    }

    // COMMISSION ORDER FORM
    @GetMapping("/commissions/new")
    public String showOrderForm(Model model) {
    }

    // FORM SUBMISSION HANDLER
    @PostMapping("/commissions")
    public String createCommission(@ModelAttribute("commission") Commission commission){

    }
}
package com.workflow.controller;

import com.workflow.model.Commission;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class DashboardController {


    // MAIN DASHBOARD VIEW !
    @GetMapping("/")
    public String viewDashboard(Model model) {
        // add list of commissions to model
        return "";
    }

    // COMMISSION ORDER FORM
    @GetMapping("/commissions/new")
    public String showOrderForm(Model model) {
        // add blank commission object to model
        return "";
    }

    // FORM SUBMISSION HANDLER
    @PostMapping("/commissions")
    public String createCommission(@ModelAttribute("commission") Commission commission){
        // save commission and redirect
        return "";

    }
}
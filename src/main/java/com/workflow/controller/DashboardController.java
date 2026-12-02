package client-workspace.src.main.java.com.workflow.controller;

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
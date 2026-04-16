package com.smartnexus.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Dashboard Controller - Collaboration Matrix
 * Main landing page with stats and overview
 */
@Controller
public class DashboardController {
    
    /**
     * Dashboard / Home page - Collaboration Matrix
     */
    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("activePage", "dashboard");
        model.addAttribute("connected", true);
        model.addAttribute("pageTitle", "Dashboard");
        
        // Stats for dashboard
        model.addAttribute("totalTransmissions", 107);
        model.addAttribute("activeSessions", 12);
        model.addAttribute("pendingActions", 8);
        model.addAttribute("engagementScore", 94);
        
        return "dashboard";
    }
    
    /**
     * Dashboard alias
     */
    @GetMapping("/dashboard")
    public String dashboardAlias(Model model) {
        return dashboard(model);
    }
}

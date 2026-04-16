package com.smartnexus.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Calendar Controller - Meeting Scheduling
 * Calendar view with meeting planning
 */
@Controller
public class CalendarController {
    
    /**
     * Calendar page - Monthly/Weekly/Daily views
     */
    @GetMapping("/calendar")
    public String calendar(Model model) {
        model.addAttribute("activePage", "calendar");
        model.addAttribute("connected", true);
        model.addAttribute("pageTitle", "Calendrier");
        
        // Calendar stats
        model.addAttribute("todayMeetings", 0);
        model.addAttribute("inProgressMeetings", 1);
        model.addAttribute("upcomingMeetings", 0);
        
        return "calendar";
    }
}

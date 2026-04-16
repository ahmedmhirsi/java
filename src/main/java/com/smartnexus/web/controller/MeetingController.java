package com.smartnexus.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Meeting Controller - Meeting Management
 * List and detail views for meetings
 */
@Controller
public class MeetingController {
    
    /**
     * Meetings list page
     */
    @GetMapping("/meetings")
    public String meetings(Model model) {
        model.addAttribute("activePage", "meetings");
        model.addAttribute("connected", true);
        model.addAttribute("pageTitle", "Meetings");
        
        // Meeting stats
        model.addAttribute("plannedMeetings", 5);
        model.addAttribute("inProgressMeetings", 1);
        model.addAttribute("completedMeetings", 12);
        
        return "meetings";
    }
    
    /**
     * Meeting detail page
     */
    @GetMapping("/meetings/{id}")
    public String meetingDetail(@PathVariable Long id, Model model) {
        model.addAttribute("activePage", "meetings");
        model.addAttribute("connected", true);
        model.addAttribute("meetingId", id);
        
        return "meeting-detail";
    }
}

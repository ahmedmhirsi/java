package com.smartnexus.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Poll Controller - Surveys and Polls
 * Sondages management interface
 */
@Controller
public class PollController {
    
    /**
     * Polls list page (Sondages)
     */
    @GetMapping("/polls")
    public String polls(Model model) {
        model.addAttribute("activePage", "polls");
        model.addAttribute("connected", true);
        model.addAttribute("pageTitle", "Sondages");
        
        // Poll stats
        model.addAttribute("activePolls", 1);
        model.addAttribute("totalVotes", 1);
        model.addAttribute("closedPolls", 0);
        
        return "polls";
    }
    
    /**
     * Poll detail/vote page
     */
    @GetMapping("/polls/{id}")
    public String pollDetail(@PathVariable Long id, Model model) {
        model.addAttribute("activePage", "polls");
        model.addAttribute("connected", true);
        model.addAttribute("pollId", id);
        
        return "poll-detail";
    }
}

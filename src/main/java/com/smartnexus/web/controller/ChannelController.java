package com.smartnexus.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Channel Controller - Communication Channels
 * Grid view of message and vocal channels
 */
@Controller
public class ChannelController {
    
    /**
     * Channels list page
     */
    @GetMapping("/channels")
    public String channels(Model model) {
        model.addAttribute("activePage", "channels");
        model.addAttribute("connected", true);
        model.addAttribute("pageTitle", "Channels");
        
        // Channel counts
        model.addAttribute("messageChannels", 8);
        model.addAttribute("vocalChannels", 4);
        model.addAttribute("totalParticipants", 42);
        
        return "channels";
    }
    
    /**
     * Channel detail page (placeholder)
     */
    @GetMapping("/channels/{id}")
    public String channelDetail(Long id, Model model) {
        model.addAttribute("activePage", "channels");
        model.addAttribute("connected", true);
        model.addAttribute("channelId", id);
        
        return "channel-detail";
    }
}

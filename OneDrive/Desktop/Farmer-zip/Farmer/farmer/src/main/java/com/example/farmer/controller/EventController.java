package com.example.farmer.controller;

import com.example.farmer.entity.Event;
import com.example.farmer.entity.User;
import com.example.farmer.service.EventService;
import com.example.farmer.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/events")
public class EventController {

    @Autowired
    private EventService eventService;

    @Autowired
    private UserService userService;

    @GetMapping
    public String listEvents(Model model) {
        model.addAttribute("events", eventService.getUpcomingEvents());
        return "events/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("event", new Event());
        return "events/add";
    }

    @PostMapping("/add")
    public String addEvent(@Valid @ModelAttribute Event event, BindingResult result) {
        if (result.hasErrors()) {
            return "events/add";
        }
        eventService.save(event);
        return "redirect:/events";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Event event = eventService.findById(id).orElse(null);
        if (event == null) {
            return "redirect:/events";
        }
        model.addAttribute("event", event);
        return "events/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateEvent(@PathVariable Long id, @Valid @ModelAttribute Event event, BindingResult result) {
        if (result.hasErrors()) {
            return "events/edit";
        }
        event.setId(id);
        eventService.save(event);
        return "redirect:/events";
    }

    @PostMapping("/delete/{id}")
    public String deleteEvent(@PathVariable Long id) {
        eventService.deleteById(id);
        return "redirect:/events";
    }

    @GetMapping("/all")
    public String listAllEvents(Model model) {
        model.addAttribute("events", eventService.getAllEvents());
        return "events/all";
    }

    @PostMapping("/register/{id}")
    public String registerForEvent(@PathVariable Long id, Authentication authentication) {
        Event event = eventService.findById(id).orElse(null);
        User user = userService.findByUsername(authentication.getName()).orElse(null);
        
        if (event != null && user != null) {
            event.getParticipants().add(user);
            user.getEvents().add(event);
            eventService.save(event);
            userService.save(user);
        }
        
        return "redirect:/events";
    }

    @PostMapping("/unregister/{id}")
    public String unregisterFromEvent(@PathVariable Long id, Authentication authentication) {
        Event event = eventService.findById(id).orElse(null);
        User user = userService.findByUsername(authentication.getName()).orElse(null);
        
        if (event != null && user != null) {
            event.getParticipants().remove(user);
            user.getEvents().remove(event);
            eventService.save(event);
            userService.save(user);
        }
        
        return "redirect:/events";
    }
}
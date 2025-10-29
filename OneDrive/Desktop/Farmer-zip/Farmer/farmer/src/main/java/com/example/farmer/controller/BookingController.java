package com.example.farmer.controller;

import com.example.farmer.entity.Booking;
import com.example.farmer.entity.User;
import com.example.farmer.service.BookingService;
import com.example.farmer.service.AssetService;
import com.example.farmer.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private AssetService assetService;

    @Autowired
    private UserService userService;

    @GetMapping
    public String listBookings(Authentication authentication, Model model) {
        User user = userService.findByUsername(authentication.getName()).orElse(null);
        model.addAttribute("bookings", bookingService.getBookingsByUser(user));
        return "bookings/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("booking", new Booking());
        model.addAttribute("assets", assetService.getAvailableAssets());
        return "bookings/add";
    }

    @PostMapping("/add")
    public String addBooking(@Valid @ModelAttribute Booking booking, 
                           BindingResult result, Authentication authentication, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("assets", assetService.getAvailableAssets());
            return "bookings/add";
        }

        User user = userService.findByUsername(authentication.getName()).orElse(null);
        booking.setUser(user);

        if (bookingService.hasConflictingBookings(booking.getAsset(), booking.getStartDate(), booking.getEndDate())) {
            model.addAttribute("error", "Asset is already booked for the selected time period");
            model.addAttribute("assets", assetService.getAvailableAssets());
            return "bookings/add";
        }

        bookingService.save(booking);
        return "redirect:/bookings";
    }

    @GetMapping("/all")
    public String listAllBookings(Model model) {
        model.addAttribute("bookings", bookingService.getAllBookings());
        return "bookings/all";
    }

    @PostMapping("/approve/{id}")
    public String approveBooking(@PathVariable Long id) {
        Booking booking = bookingService.findById(id).orElse(null);
        if (booking != null) {
            booking.setStatus(Booking.BookingStatus.APPROVED);
            bookingService.save(booking);
        }
        return "redirect:/bookings/all";
    }
}
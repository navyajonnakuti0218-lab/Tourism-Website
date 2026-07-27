package com.tourismwebsite.tourismwebsite.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.tourismwebsite.tourismwebsite.model.Booking;
import com.tourismwebsite.tourismwebsite.service.BookingService;

@Controller
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @GetMapping("/book")
public String bookingPage(Model model,
                          @RequestParam String placeName,
                          @RequestParam double price,
                          @RequestParam(required = false) String paymentId) { 

        Booking booking = new Booking();
        booking.setPlaceName(placeName);
        booking.setPrice(price);
        booking.setPaymentId(paymentId);
        booking.setPaymentStatus("SUCCESS");

        model.addAttribute("booking", booking);

        return "booking";
    }

    @PostMapping("/book")
    public String saveBooking(@ModelAttribute Booking booking) {

        bookingService.saveBooking(booking);

        return "redirect:/packages";
    }
    @GetMapping("/mybookings")
public String myBookings(Model model) {

    model.addAttribute("bookings", bookingService.getAllBookings());

    return "mybookings";
}

@GetMapping("/payment")
public String paymentPage(
        @RequestParam String placeName,
        @RequestParam double price,
        Model model) {

    model.addAttribute("placeName", placeName);
    model.addAttribute("price", price);

    return "payment";
}
@PostMapping("/payment-success")
public String paymentSuccess() {

    return "redirect:/packages";
}
@GetMapping("/cancel-booking/{id}")
public String cancelBooking(@PathVariable Long id) {

    bookingService.cancelBooking(id);

    return "redirect:/mybookings";
}
}
package com.tourismwebsite.tourismwebsite.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.tourismwebsite.tourismwebsite.model.Booking;
import com.tourismwebsite.tourismwebsite.repository.BookingRepository;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    public Booking saveBooking(Booking booking) {
        return bookingRepository.save(booking);
    }
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
    
    public void cancelBooking(Long id) {
    bookingRepository.deleteById(id);
}
}
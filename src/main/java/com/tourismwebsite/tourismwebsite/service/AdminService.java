package com.tourismwebsite.tourismwebsite.service;
import com.tourismwebsite.tourismwebsite.repository.UserRepository;
import com.tourismwebsite.tourismwebsite.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tourismwebsite.tourismwebsite.model.Admin;
import com.tourismwebsite.tourismwebsite.repository.AdminRepository;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    public Admin login(String username, String password) {
        Admin admin = adminRepository.findByUsername(username);

        if (admin != null && admin.getPassword().equals(password)) {
            return admin;
        }

        return null;
    }
    public long getTotalUsers() {
    return userRepository.count();
}

public long getTotalBookings() {
    return bookingRepository.count();
}
    @Autowired
private UserRepository userRepository;

@Autowired
private BookingRepository bookingRepository;
}
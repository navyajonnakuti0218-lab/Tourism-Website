package com.tourismwebsite.tourismwebsite.controller;
import com.tourismwebsite.tourismwebsite.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ModelAttribute;
import com.tourismwebsite.tourismwebsite.model.Admin;
import com.tourismwebsite.tourismwebsite.model.TourPackage;
import com.tourismwebsite.tourismwebsite.service.AdminService;
import com.tourismwebsite.tourismwebsite.service.BookingService;
import com.tourismwebsite.tourismwebsite.service.BookingService;
import com.tourismwebsite.tourismwebsite.service.UserService;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import com.tourismwebsite.tourismwebsite.model.TourPackage;
import com.tourismwebsite.tourismwebsite.service.TourPackageService;
import com.tourismwebsite.tourismwebsite.service.UserService;
import com.tourismwebsite.tourismwebsite.service.AdminService;


@Controller
public class AdminController {

    @Autowired
private AdminService adminService;

@Autowired
private TourPackageService tourPackageService;
@Autowired
private BookingService bookingService;

@Autowired
private UserService userService;
    @GetMapping("/admin/login")
    public String adminLoginPage() {
        return "admin-login";
    }
    @GetMapping("/admin/logout")
public String adminLogout() {
    return "redirect:/admin/login";
}

    @PostMapping("/admin/login")
        public String adminLogin(@RequestParam String username,
                                @RequestParam String password) {

    System.out.println("=========== ADMIN LOGIN ===========");
    System.out.println("Username: " + username);
    System.out.println("Password: " + password);

    Admin admin = adminService.login(username, password);

    System.out.println("Admin Object = " + admin);

    if (admin != null) {
        System.out.println("LOGIN SUCCESS");
        return "redirect:/admin/dashboard";
    }

    System.out.println("LOGIN FAILED");
    return "redirect:/admin/login";
}

    @GetMapping("/admin/dashboard")
public String dashboard(Model model) {

    model.addAttribute("totalPackages",
            tourPackageService.getAllPackages().size());

    model.addAttribute("totalBookings",
            bookingService.getAllBookings().size());

    model.addAttribute("totalUsers",
            userService.getAllUsers().size());
    model.addAttribute("bookings", 
            bookingService.getAllBookings());        

    return "admin-dashboard";
}
    @GetMapping("/admin/add-package")
    public String addPackageForm(Model model) {
    model.addAttribute("tourPackage", new TourPackage());
    return "add-package";
}

    @PostMapping("/admin/add-package")
    public String savePackage(@ModelAttribute TourPackage tourPackage) {
    tourPackageService.savePackage(tourPackage);

    return "redirect:/packages";
}
@GetMapping("/admin/edit-package/{id}")
public String editPackage(@PathVariable Long id, Model model) {

    TourPackage tourPackage = tourPackageService.getPackageById(id);

    model.addAttribute("tourPackage", tourPackage);

    return "edit-package";
}
@PostMapping("/admin/update-package")
public String updatePackage(@ModelAttribute TourPackage tourPackage) {

    tourPackageService.updatePackage(tourPackage);

    return "redirect:/packages";
}
@GetMapping("/admin/users")
public String viewUsers(Model model) {

    model.addAttribute("users", userService.getAllUsers());

    return "users";
}

}
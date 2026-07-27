package com.tourismwebsite.tourismwebsite.controller;

import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import com.tourismwebsite.tourismwebsite.model.TourPackage;
import com.tourismwebsite.tourismwebsite.service.TourPackageService;

@Controller
public class TourPackageController {

    @Autowired
    private TourPackageService tourPackageService;

    @GetMapping("/packages")
    public String viewPackages(Model model) {

        List<TourPackage> packages = tourPackageService.getAllPackages();

        model.addAttribute("packages", packages);

        return "packages";
    }
    @GetMapping("/admin/delete-package/{id}")
public String deletePackage(@PathVariable Long id) {

    tourPackageService.deletePackage(id);

    return "redirect:/packages";
}

@GetMapping("/search")
public String searchPackages(@RequestParam String keyword, Model model) {

    model.addAttribute("packages",
            tourPackageService.searchPackages(keyword));

    return "packages";
}
@GetMapping("/package/{id}")
public String packageDetails(@PathVariable Long id, Model model) {

    TourPackage tourPackage = tourPackageService.getPackageById(id);

    model.addAttribute("tourPackage", tourPackage);

    return "package-details";
}
}
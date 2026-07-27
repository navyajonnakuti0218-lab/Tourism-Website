package com.tourismwebsite.tourismwebsite.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tourismwebsite.tourismwebsite.model.TourPackage;
import com.tourismwebsite.tourismwebsite.repository.TourPackageRepository;

@Service
public class TourPackageService {

    @Autowired
    private TourPackageRepository tourPackageRepository;

    public List<TourPackage> getAllPackages() {
        return tourPackageRepository.findAll();
    }

    public void savePackage(TourPackage tourPackage) {
        tourPackageRepository.save(tourPackage);
    }
    public void deletePackage(Long id) {
    tourPackageRepository.deleteById(id);
}
public TourPackage getPackageById(Long id) {
    return tourPackageRepository.findById(id).orElse(null);
}

public List<TourPackage> searchPackages(String keyword) {
    return tourPackageRepository.findByPlaceNameContainingIgnoreCase(keyword);
}

public void updatePackage(TourPackage tourPackage) {
    tourPackageRepository.save(tourPackage);
}

}
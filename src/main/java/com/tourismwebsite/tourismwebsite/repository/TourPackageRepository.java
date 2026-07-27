package com.tourismwebsite.tourismwebsite.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tourismwebsite.tourismwebsite.model.TourPackage;

@Repository
public interface TourPackageRepository extends JpaRepository<TourPackage, Long> {

    List<TourPackage> findByPlaceNameContainingIgnoreCase(String placeName);

}
package com.api.parking_control.services;

import com.api.parking_control.models.ParkingSpotModel;
import com.api.parking_control.repositories.ParkingSportRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ParkingSpotService {
    final ParkingSportRepository parkingSportRepository;

    public ParkingSpotService(ParkingSportRepository parkingSportRepository) {
        this.parkingSportRepository = parkingSportRepository;
    }

    public ParkingSpotModel save(ParkingSpotModel parkingSpotModel) {
        return parkingSportRepository.save(parkingSpotModel);
    }

    public boolean existsByLicensePlateCar(String licensePlateCar) {
        return parkingSportRepository.existsByLicensePlateCar(licensePlateCar);
    }

    public boolean existisByParkingSpotNumber(String parkingSpotNumber) {
        return parkingSportRepository.existsByParkingSpotNumber(parkingSpotNumber);
    }

    public boolean existsByApartmentAndBlock(String apartment, String block) {
        return parkingSportRepository.existsByApartmentAndBlock(apartment, block);
    }

    public List<ParkingSpotModel> findAll(ParkingSpotModel parkingSpotModel){
        return parkingSportRepository.findAll();
    }

    public Optional<ParkingSpotModel> findById(UUID id){
        return parkingSportRepository.findById(id);
    }

    public void delete(ParkingSpotModel parkingSpotModel){
        parkingSportRepository.delete(parkingSpotModel);
    }
}

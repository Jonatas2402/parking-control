package com.api.parking_control.services;

import com.api.parking_control.models.ParkingSpotModel;
import com.api.parking_control.repositories.ParkingSportRepository;
import org.springframework.stereotype.Service;

@Service
public class ParkingSpotService {
    final ParkingSportRepository parkingSportRepository;

    public ParkingSpotService(ParkingSportRepository parkingSportRepository) {
        this.parkingSportRepository = parkingSportRepository;
    }

    public ParkingSpotModel save(ParkingSpotModel parkingSpotModel) {
        return parkingSportRepository.save(parkingSpotModel);
    }

}

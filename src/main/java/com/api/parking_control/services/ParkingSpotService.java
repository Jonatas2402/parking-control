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
    /*Melhor forma de injetar um componente é via construtor.*/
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

    public List<ParkingSpotModel> findAll(){
        return parkingSportRepository.findAll();
    }

    public Optional<ParkingSpotModel> findById(UUID id){
        return parkingSportRepository.findById(id);
    }

    public void delete(ParkingSpotModel parkingSpotModel){
        parkingSportRepository.delete(parkingSpotModel);
    }
    public ParkingSpotModel Atualiza(UUID id, ParkingSpotModel parkingSpotModel){
        ParkingSpotModel buscaId = parkingSportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Id não encontrado."));

        buscaId.setParkingSpotNumber(parkingSpotModel.getParkingSpotNumber());
        buscaId.setColorCar(parkingSpotModel.getColorCar());
        buscaId.setBlock(parkingSpotModel.getBlock());
        buscaId.setModelCar(parkingSpotModel.getModelCar());
        buscaId.setLicensePlateCar(parkingSpotModel.getLicensePlateCar());
        buscaId.setBrandCar(parkingSpotModel.getBrandCar());
        buscaId.setApartment(parkingSpotModel.getApartment());
        buscaId.setResponsibleName(parkingSpotModel.getResponsibleName());

        return parkingSportRepository.save(buscaId);

    }
}

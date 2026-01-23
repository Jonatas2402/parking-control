package com.api.parking_control.DTOs;

import com.api.parking_control.models.ParkingSpotModel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ParkingSpotDTO(@NotBlank(message = "O campo parkingNumber não pode fica em branco")
                             String parkingNumber,
                             @NotBlank(message = "O campo licensePlateCar não pode fica em branco")
                             @Size(max = 7)
                             String licensePlateCar,
                             @NotBlank(message = "O campo brandCar não pode fica em branco")
                             String brandCar,
                             @NotBlank(message = "O campo modelCar não pode fica em branco")
                             String modelCar,
                             @NotBlank(message = "O campo colorCar não pode fica em branco")
                             String colorCar,
                             @NotBlank(message = "Este campo não pode fica em branco")
                             String responsibleName,
                             @NotBlank(message = "Este campo não pode fica em branco")
                             String apartment,
                             @NotBlank(message = "Este campo não pode fica em branco")
                             String block) {
    public ParkingSpotModel toEntity(){
        ParkingSpotModel parkingSpotModel = new ParkingSpotModel();
        parkingSpotModel.setParkingSpotNumber(parkingNumber);
        parkingSpotModel.setLicensePlateCar(licensePlateCar);
        parkingSpotModel.setBrandCar(brandCar);
        parkingSpotModel.setModelCar(modelCar);
        parkingSpotModel.setColorCar(colorCar);
        parkingSpotModel.setResponsibleName(responsibleName);
        parkingSpotModel.setApartment(apartment);
        parkingSpotModel.setBlock(block);
        return parkingSpotModel;
    }
}


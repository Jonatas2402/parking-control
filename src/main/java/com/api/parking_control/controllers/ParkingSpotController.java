package com.api.parking_control.controllers;

import com.api.parking_control.DTOs.ParkingSpotDTO;
import com.api.parking_control.models.ParkingSpotModel;
import com.api.parking_control.services.ParkingSpotService;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/parking-spot")//defini a url da página
public class ParkingSpotController {

    final ParkingSpotService parkingSpotService;

    public ParkingSpotController(ParkingSpotService parkingSpotService) {
        this.parkingSpotService = parkingSpotService;
    }
    @PostMapping
    public ResponseEntity<Object> saveParkingSpot(@RequestBody @Valid ParkingSpotDTO parkingSpotDTO){
        if (parkingSpotService.existisByParkingSpotNumber(parkingSpotDTO.parkingNumber())){
            return ResponseEntity.status(HttpStatus.CONFLICT).body("conflito:Número da vaga já esta em uso.");
        }
        if (parkingSpotService.existsByLicensePlateCar(parkingSpotDTO.licensePlateCar())){
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Conflito: A placa do carro já está em uso.");
        }
        if (parkingSpotService.existsByApartmentAndBlock(parkingSpotDTO.apartment(), parkingSpotDTO.block())){
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Conflito: Vaga de estacionamento já registrada para esse apartamento/bloco");
        }
        var parkingSpotModel = parkingSpotDTO.toEntity();
        parkingSpotModel.setRegistrationDate(LocalDateTime.now(ZoneId.of("UTC")));
        return ResponseEntity.status(HttpStatus.CREATED).body(parkingSpotService.save(parkingSpotModel));
    }
    @GetMapping
    public ResponseEntity<List<ParkingSpotModel>> findAll(ParkingSpotModel parkingSpotModel) {
        return ResponseEntity.status(HttpStatus.OK).body(parkingSpotService.findAll(parkingSpotModel));
    }
    @GetMapping("{id}")
    public ResponseEntity<Object> findById(@PathVariable("id")UUID id) {
        Optional<ParkingSpotModel> parkingSpotModelOptional = parkingSpotService.findById(id);
        if (!parkingSpotModelOptional.isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Vaga de estacionamento não encontrada.");
        }
        return ResponseEntity.status(HttpStatus.OK).body(parkingSpotModelOptional.get());
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Object> deleteById(@PathVariable("id") UUID id){
        Optional<ParkingSpotModel> parkingSpotModelOptional = parkingSpotService.findById(id);
        if (!parkingSpotModelOptional.isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Vaga de estacionamento não encontrada.");
        }
        parkingSpotService.delete(parkingSpotModelOptional.get());
        return ResponseEntity.status(HttpStatus.OK).body("Vaga de estacionamento excluída com sucesso.");
    }
    @PutMapping("{id}")
    public ResponseEntity<Object> updateParkingSpot(@PathVariable("id") UUID id, @RequestBody @Valid ParkingSpotDTO parkingSpotDTO) {
        Optional<ParkingSpotModel> parkingSpotModelOptional = parkingSpotService.findById(id);
        if (!parkingSpotModelOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Vaga não encontrada.");
        }
        var parkingSpotModel = parkingSpotDTO.toEntity();
        parkingSpotModel.setId(parkingSpotModelOptional.get().getId());
        parkingSpotModel.setRegistrationDate(parkingSpotModelOptional.get().getRegistrationDate());
        return ResponseEntity.status(HttpStatus.OK).body(parkingSpotService.save(parkingSpotModel));
    }


}

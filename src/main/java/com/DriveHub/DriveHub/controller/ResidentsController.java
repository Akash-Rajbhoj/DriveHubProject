package com.DriveHub.DriveHub.controller;
import com.DriveHub.DriveHub.Entity.Resident;
import com.DriveHub.DriveHub.service.ResidentService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

    @RestController
    @RequestMapping("/residents")
    public  class ResidentsController {

        @Autowired
        private ResidentService residentService;

        @PostMapping("/addresident")
        public ResponseEntity<Resident> addResident(@RequestBody Resident resident){
        Resident saveResident  =residentService.addResident(resident);
            return ResponseEntity.ok(saveResident);
        }

    }


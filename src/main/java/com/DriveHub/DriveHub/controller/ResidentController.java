package com.DriveHub.DriveHub.controller;

import com.DriveHub.DriveHub.Entity.Resident;
import com.DriveHub.DriveHub.repository.ResidentRepository;
import com.DriveHub.DriveHub.service.ResidentService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import org.hibernate.mapping.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

public class ResidentController {
    private ResidentRepository resident;

    @RestController
    @RequestMapping("/residents")
    public class ResidentsController {
        @Autowired
        private ResidentService residentService;
        @PostMapping
        public Resident createResident(@RequestBody Resident resident ) {
            return residentService.PostResident(resident);
        }
    }
}

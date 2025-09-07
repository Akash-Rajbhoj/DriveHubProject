package com.DriveHub.DriveHub.service;

import com.DriveHub.DriveHub.Entity.Resident;
import com.DriveHub.DriveHub.repository.ResidentRepository;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import org.hibernate.mapping.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;

public interface ResidentService {
    Resident PostResident(@RequestBody Resident resident);
}
package com.DriveHub.DriveHub.serviceimpl;

import com.DriveHub.DriveHub.Entity.Resident;
import com.DriveHub.DriveHub.Entity.Vehicle;
import com.DriveHub.DriveHub.repository.ResidentRepository;
import com.DriveHub.DriveHub.service.ResidentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class ResidentServiceImpl implements ResidentService {
    @Autowired
    private ResidentRepository residentRepository;


    @Override
    public Resident addResident(Resident resident) {
        if(resident.getVehicleList() !=null){
            for(Vehicle vehicle:resident.getVehicleList()){
                vehicle.setResident(resident);
            }
        }
        return residentRepository.save(resident);
    }

}









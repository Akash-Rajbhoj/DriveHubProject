package com.DriveHub.DriveHub.service;

import com.DriveHub.DriveHub.Entity.Resident;
import com.DriveHub.DriveHub.Entity.Vehicle;

public interface VehicleService {

    Vehicle create(Vehicle vehicle);

    Resident findCompleteUserDetailsByVehicleNumber(String vehicleNumber);
}

package com.DriveHub.DriveHub.repository;

import com.DriveHub.DriveHub.Entity.Resident;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResidentRepository extends JpaRepository<Resident,Long> {
List<Resident> findByName(String name);
    }


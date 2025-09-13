package com.DriveHub.DriveHub.repository;

import com.DriveHub.DriveHub.Entity.Resident;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResidentRepository extends JpaRepository<Resident,Long> {
    }


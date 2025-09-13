package com.DriveHub.DriveHub.Entity;
import com.fasterxml.jackson.annotation.JsonBackReference;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "vehicles", uniqueConstraints = {@UniqueConstraint(columnNames = "vehicleNumber")})

@NoArgsConstructor @AllArgsConstructor @Builder
@Setter @Getter
public class Vehicle {
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String vehicleNumber;

    @NotBlank
    private String vehicleName;

    private String color;

    @Enumerated(EnumType.STRING)
    private vehicleType type;

    @CreationTimestamp
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime registrationStart;
    private LocalDateTime registrationEnd;

    private boolean isVehicleActive;

    @ManyToOne
    @JoinColumn(name = "residents_id")
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    @JsonBackReference
    private Resident resident;

    public enum vehicleType {
        CAR,
        MOPED,
        BIKE
    }


}

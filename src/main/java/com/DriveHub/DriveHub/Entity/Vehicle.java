package com.DriveHub.DriveHub.Entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "vehicles", uniqueConstraints = {@UniqueConstraint(columnNames = "vehicleNumber")})
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Vehicle {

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

    private LocalDateTime registrationStart;
    private LocalDateTime registrationEnd;

    private boolean isVehicleActive;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resident_id")
    @NotNull
    private Resident resident;

    public enum vehicleType {
        CAR,
        MOPED,
        BIKE
    }
}

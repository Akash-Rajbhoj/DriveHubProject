package com.DriveHub.DriveHub.Entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "residents")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Resident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    private String lname;

    @NotBlank
    private String flatNo;

    @NotBlank
    private String phoneNumber;

    @Email
    private String email;

    @Enumerated(EnumType.STRING)
    private ResidentType residentType;

    @OneToMany(mappedBy = "resident", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Vehicle> vehicleList = new ArrayList<>();
public enum ResidentType
    {
        TENANT,
        OWNER
    }
}

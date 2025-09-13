package com.DriveHub.DriveHub.Entity;
import com.fasterxml.jackson.annotation.JsonBackReference;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "resident")
@NoArgsConstructor @AllArgsConstructor @Builder
@Setter @Getter
public class Resident {
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String name;

    private String lname;

    private String flatNo;

    private String phoneNumber;

    private String email;

    @Enumerated(EnumType.STRING)
    private ResidentType residentType;

    @OneToMany(mappedBy = "resident", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonBackReference
    private List<Vehicle> vehicleList = new ArrayList<>();
public enum ResidentType
    {
        TENANT,
        OWNER
    }


}

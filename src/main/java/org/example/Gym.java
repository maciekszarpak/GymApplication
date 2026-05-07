package org.example;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Gym {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Gym cannot have the same name
    @Column(unique = true, nullable = false)
    private String name;
    private String address;
    private String phone;
}
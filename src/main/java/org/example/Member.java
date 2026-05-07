package org.example;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
//Ensure that member is registered only once
@Table(uniqueConstraints = @UniqueConstraint
        (columnNames={"fullName","email"}))
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String email;

    private LocalDate startDate;

    @Enumerated(EnumType.STRING)
    private MemberStatus status;

    @ManyToOne
    private MembershipPlan plan;
}
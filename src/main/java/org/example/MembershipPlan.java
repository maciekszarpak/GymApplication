package org.example;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter
@Setter

// There cannot be plans
// with the same name  in one gym
@Table(
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"name", "gym_id"}
        )
)
@NoArgsConstructor
@AllArgsConstructor
public class MembershipPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private PlanType type;

    private BigDecimal price;
    private String currency;

    private Integer duration;
    private Integer maxMembers;

    @ManyToOne
    private Gym gym;
}
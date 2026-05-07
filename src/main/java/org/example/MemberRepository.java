package org.example;


import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;

public interface MemberRepository extends JpaRepository<Member, Long> {

    // How many active users
    @Query("SELECT COUNT(m) FROM Member m WHERE m.plan.id = :planId AND m.status = 'ACTIVE'")
    long countActiveMembers(@Param("planId") Long planId);


    @Query("""
    SELECT new org.example.RevenueReportDTO(
        m.plan.gym.name, m.plan.currency,SUM(m.plan.price))
    FROM Member m
    WHERE m.status = 'ACTIVE'
    GROUP BY m.plan.gym.name, m.plan.currency
    ORDER BY m.plan.gym.name""")
    List<RevenueReportDTO> getRevenueReport();
}
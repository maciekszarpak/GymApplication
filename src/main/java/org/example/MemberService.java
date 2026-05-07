package org.example;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.*;

@Transactional
@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final MembershipPlanRepository planRepository;

    public Member register(Long planId, String name, String email) {

        // Checking if plan exists
        MembershipPlan plan = planRepository.findById(planId).orElseThrow(()
                -> new RuntimeException("Plan not found"));

        long active = memberRepository.countActiveMembers(planId);

        // Checking if plan is full
        if (active >= plan.getMaxMembers()) {
            throw new RuntimeException("Plan is full");
        }

        Member m = new Member();
        m.setFullName(name);
        m.setEmail(email);
        m.setStartDate(LocalDate.now());
        m.setStatus(MemberStatus.ACTIVE);
        m.setPlan(plan);

        return memberRepository.save(m);
    }

    public void cancel(Long memberId) {


        //checking if member exists
        Member m = memberRepository.findById(memberId).orElseThrow(()
                -> new RuntimeException("Member not found"));

        //checking if member is canceled
        if(m.getStatus() == MemberStatus.CANCELLED){
            throw new RuntimeException("Member already cancelled");
        }


        m.setStatus(MemberStatus.CANCELLED);
        memberRepository.save(m);
    }
    public void activate(Long memberId){

        // Checking if member exists
        Member m = memberRepository.findById(memberId).orElseThrow(()
                -> new RuntimeException("Member not found"));

        // Checking if member is active
        if(m.getStatus() == MemberStatus.ACTIVE){
            throw new RuntimeException("Member already active");
        }

        Long planId = m.getPlan().getId();

        long activeMembers = memberRepository.countActiveMembers(planId);

        //Checking if plan is full
        if (activeMembers >= m.getPlan().getMaxMembers()) {
            throw new RuntimeException("Plan is full");
        }

        m.setStatus(MemberStatus.ACTIVE);
        m.setStartDate(LocalDate.now());
        memberRepository.save(m);
    }

    public Member changePlan(Long memberId, Long newPlanId){

        // Checking if member exists
        Member m = memberRepository.findById(memberId).orElseThrow(()
                -> new RuntimeException("Member not found"));

        // Checking if plan exists
        MembershipPlan newPlan = planRepository.findById(newPlanId).orElseThrow(()
                -> new RuntimeException("Plan not found"));

        // Checking if member is registered to this plan
        if(m.getPlan().getId().equals(newPlanId)){
            throw new RuntimeException("Member already registered to this plan");
        }

        long active = memberRepository.countActiveMembers(newPlanId);

        // Checking if plan is full
        if(m.getStatus()==MemberStatus.ACTIVE && active >= newPlan.getMaxMembers()){
            throw new RuntimeException("Plan is full");
        }

        m.setPlan(newPlan);
        m.setStartDate(LocalDate.now());

        return memberRepository.save(m);
    }

    public List<RevenueReportDTO> getRevenueReport() {
        return memberRepository.getRevenueReport();
    }
}
package org.example;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService service;
    private final MemberRepository repository;

    @PostMapping("/{planId}")
    public Member register(@PathVariable Long planId, @RequestBody Map<String, String> body) {
        return service.register(planId, body.get("name"), body.get("email"));
    }

    @GetMapping
    public List<Member> getAll() {
        return repository.findAll();
    }

    @PutMapping("/cancel/{id}")
    public void cancel(@PathVariable Long id) {
        service.cancel(id);
    }
    @PutMapping("/activate/{id}")
    public void activate(@PathVariable Long id){
        service.activate(id);
    }

    @PutMapping("/{memberId}/change-plan/{newPlanId}")
    public Member changePlan(@PathVariable Long memberId,
                             @PathVariable Long newPlanId){
        return service.changePlan(memberId, newPlanId);
    }

    @GetMapping("/revenue")
    public List<RevenueReportDTO> revenueReport() {
        return service.getRevenueReport();
    }
}
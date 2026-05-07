package org.example;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/plans")
@RequiredArgsConstructor
public class PlanController {

    private final MembershipPlanRepository repository;
    private final GymRepository gymRepository;

    @PostMapping("/{gymId}")
    public MembershipPlan create(@PathVariable Long gymId, @RequestBody MembershipPlan plan) {
        Gym gym = gymRepository.findById(gymId).orElseThrow();
        plan.setGym(gym);
        return repository.save(plan);
    }

    @GetMapping("/{gymId}")
    public List<MembershipPlan> getByGym(@PathVariable Long gymId) {
        return repository.findByGymId(gymId);
    }
}
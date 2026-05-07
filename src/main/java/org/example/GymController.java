package org.example;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/gyms")
@RequiredArgsConstructor
public class GymController {

    private final GymRepository gymRepository;

    @PostMapping
    public Gym create(@RequestBody Gym gym) {
        return gymRepository.save(gym);
    }

    @GetMapping
    public List<Gym> getAll() {
        return gymRepository.findAll();
    }
}
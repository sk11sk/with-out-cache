package com.cache;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.*;

@RestController
@RequestMapping("/train-search")
public class TrainController {

    @Autowired
    private TrainService trainService;

    @GetMapping
    public Map<String, Object> getTrains(@RequestParam String from, @RequestParam String to) {
        Map<String, Object> result = trainService.slowFetch(from, to);

        return Map.of(
                "source", "no_cache",
                "data", result
        );
    }
}

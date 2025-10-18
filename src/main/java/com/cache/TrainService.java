package com.cache;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class TrainService {

    public Map<String, Object> slowFetch(String from, String to) {
        try {
            Thread.sleep(3000); // Simulate slow DB/API
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Map<String, Object> result = new HashMap<>();
        result.put("from", from);
        result.put("to", to);
        result.put("trains", List.of("Rajdhani", "Duronto", "Express"));
        return result;
    }
}

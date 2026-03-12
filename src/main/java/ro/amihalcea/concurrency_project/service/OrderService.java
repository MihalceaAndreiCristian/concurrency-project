package ro.amihalcea.concurrency_project.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class OrderService {

    private final Map<String, Integer> stock = new HashMap<>();

    public boolean reserve(String productId, int quantity) {
        Integer current = stock.get(productId);
        if (current >= quantity) {
            stock.put(productId, current - quantity);
            return true;
        }
        return false;
    }
}

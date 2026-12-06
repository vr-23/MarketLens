package net.vr.marketlens.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/api/health")
    public String newHealthCheck() {
        return "OK to Health";
    }

}

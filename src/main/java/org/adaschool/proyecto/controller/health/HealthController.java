package org.adaschool.proyecto.controller.health;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/health")
public class HealthController {
    @GetMapping
    public String checkAPI() {
        return "<h1>The API is working ok!</h1>";
    }
}

package ua.opnu.labwork2.controllers;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Метрики сервісу")
public class ActuatorController {

    @GetMapping("/actuator/health")
    public ResponseEntity<String> serverHealth() {
        return ResponseEntity.ok("/actuator/health is OK");
    }

    @GetMapping("/actuator/metrics")
    public ResponseEntity<String> serverMetrics() {
        return ResponseEntity.ok("/actuator/metrics is OK");
    }

    @GetMapping("/actuator/prometheus")
    public ResponseEntity<String> serverPrometheus() {
        return ResponseEntity.ok("/actuator/prometheus is OK");
    }
}

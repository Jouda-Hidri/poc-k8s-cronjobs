package io.token.k8scronjobs.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthCheck {
    @RequestMapping(value = "/_/readiness", method = RequestMethod.GET)
    public ResponseEntity<String> readinessCheck() {
        return ResponseEntity.ok("OK");
    }

    @RequestMapping(value = "/_/liveness", method = RequestMethod.GET)
    public ResponseEntity<String> livenessCheck() {
        return ResponseEntity.ok("OK");
    }
}

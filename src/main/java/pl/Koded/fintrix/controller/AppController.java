package pl.Koded.fintrix.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class AppController {
    public ResponseEntity<String> AppController() {
        return ResponseEntity.ok("Fintrix API v1");
    }
}

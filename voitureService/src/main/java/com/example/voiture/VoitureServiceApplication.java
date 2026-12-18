package com.example.voiture;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@EnableDiscoveryClient
@SpringBootApplication
public class VoitureServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(VoitureServiceApplication.class, args);
    }

    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
class Voiture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String brand;
    private String model;
    private String matricule;
    private Long clientId;
}

interface VoitureRepository extends JpaRepository<Voiture, Long> {}

@RestController
@RequestMapping("/api/voiture")
@RequiredArgsConstructor
class VoitureController {
    private final VoitureRepository repo;

    @GetMapping
    public List<Voiture> findAll() { return repo.findAll(); }

    @PostMapping
    public Voiture save(@RequestBody Voiture v) { return repo.save(v); }
}

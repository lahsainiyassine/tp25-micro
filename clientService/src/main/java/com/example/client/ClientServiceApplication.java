package com.example.client;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@EnableDiscoveryClient
@SpringBootApplication
public class ClientServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(ClientServiceApplication.class, args);
    }
}

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private Float age;
}

interface ClientRepository extends JpaRepository<Client, Long> {}

@RestController
@RequestMapping("/api/client")
@RequiredArgsConstructor
class ClientController {
    private final ClientRepository repo;

    @GetMapping
    public List<Client> findAll() { return repo.findAll(); }

    @GetMapping("/{id}")
    public Client findById(@PathVariable Long id) { return repo.findById(id).orElse(null); }

    @PostMapping
    public Client save(@RequestBody Client c) { return repo.save(c); }
}

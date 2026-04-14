package com.marko.product_catalog.controller;

import com.marko.product_catalog.dto.ProducerDTO;
import com.marko.product_catalog.model.Producer;
import com.marko.product_catalog.repository.ProducerRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/producers")
@RequiredArgsConstructor
public class ProducerController {

    private final ProducerRepository producerRepository;

    @GetMapping
    public List<ProducerDTO> getAll() {
        return producerRepository.findAll()
                .stream()
                .map(p -> new ProducerDTO(p.getId(), p.getName()))
                .toList();
    }

    @PostMapping
    public ResponseEntity<ProducerDTO> create(@Valid @RequestBody ProducerDTO dto) {

        Producer producer = Producer.builder()
                .name(dto.name())
                .build();

        Producer saved = producerRepository.save(producer);

        return ResponseEntity.ok(new ProducerDTO(saved.getId(), saved.getName()));
    }
}
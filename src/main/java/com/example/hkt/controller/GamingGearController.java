package com.example.hkt.controller;

import com.example.hkt.model.dto.GamingGearDTO;
import com.example.hkt.model.dto.PatchGamingGearDTO;
import com.example.hkt.model.entity.GamingGear;
import com.example.hkt.service.GamingGearService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/api/gears")
@RequiredArgsConstructor
public class GamingGearController {
    private final GamingGearService service;

    @GetMapping
    public ResponseEntity<List<GamingGear>> getAll() {
        log.info("List of Gears");
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GamingGear> getById(@PathVariable Integer id) {
        log.info("Get Gear with id: {}", id);
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<GamingGear> create(@Valid @RequestBody GamingGearDTO dto) {
        log.info("Creating new Gaming Gear: {}", dto.getProduct_name());
        GamingGear created = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GamingGear> update(@PathVariable Integer id, @Valid @RequestBody GamingGearDTO dto) {
        log.info("Updating Gaming Gear with id: {}", id);
        GamingGear updated = service.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<GamingGear> patch(@PathVariable Integer id, @Valid @RequestBody PatchGamingGearDTO dto) {
        log.info("Patching Gaming Gear with id: {}", id);
        GamingGear patched = service.patch(id, dto);
        return ResponseEntity.ok(patched);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (service.getById(id) != null) {
            log.info("Gaming Gear with id {} is deleting", id);
        }
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

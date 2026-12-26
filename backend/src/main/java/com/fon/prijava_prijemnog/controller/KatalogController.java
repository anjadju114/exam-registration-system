package com.fon.prijava_prijemnog.controller;

import com.fon.prijava_prijemnog.dto.KatalogDTO;
import com.fon.prijava_prijemnog.service.KatalogService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/katalozi")
public class KatalogController {

    @Autowired
    private KatalogService katalogService;

    @PostMapping
    public KatalogDTO save(@Valid @RequestBody KatalogDTO dto) {
        return katalogService.save(dto);
    }

    @PutMapping("/{id}")
    public KatalogDTO update(@PathVariable Integer id, @Valid @RequestBody KatalogDTO dto) {
        return katalogService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        katalogService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public KatalogDTO findById(@PathVariable Integer id) {
        return katalogService.findById(id);
    }

    @GetMapping
    public List<KatalogDTO> findAll() {
        return katalogService.findAll();
    }

    @GetMapping("/vazeci")
    public KatalogDTO findVazeciKatalog() {
        return katalogService.findVazeciKatalog();
    }
}

package com.fon.prijava_prijemnog.controller;

import com.fon.prijava_prijemnog.dto.TerminDTO;
import com.fon.prijava_prijemnog.enums.VrstaIspita;
import com.fon.prijava_prijemnog.service.TerminService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/termini")
public class TerminController {

    @Autowired
    private TerminService terminService;

    @PostMapping
    public TerminDTO save(@Valid @RequestBody TerminDTO dto) {
        return terminService.save(dto);
    }

    @PutMapping("/{id}")
    public TerminDTO update(@PathVariable Integer id, @Valid @RequestBody TerminDTO dto) {
        return terminService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        terminService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public TerminDTO findById(@PathVariable Integer id) {
        return terminService.findById(id);
    }

    @GetMapping
    public List<TerminDTO> findAll() {
        return terminService.findAll();
    }

    @GetMapping("/raspolozivi")
    public List<TerminDTO> findRaspolozivi() {
        return terminService.findRaspolozivi();
    }

    @GetMapping("/vrsta/{vrstaIspita}")
    public List<TerminDTO> findByVrstaIspita(@PathVariable VrstaIspita vrstaIspita) {
        return terminService.findByVrstaIspita(vrstaIspita);
    }
}

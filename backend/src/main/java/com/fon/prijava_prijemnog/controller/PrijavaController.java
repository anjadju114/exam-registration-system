package com.fon.prijava_prijemnog.controller;

import com.fon.prijava_prijemnog.dto.PrijavaDTO;
import com.fon.prijava_prijemnog.enums.StatusPrijave;
import com.fon.prijava_prijemnog.service.PrijavaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prijave")
public class PrijavaController {

    @Autowired
    private PrijavaService prijavaService;
    
    @PostMapping
    public PrijavaDTO save(@Valid @RequestBody PrijavaDTO dto) {
        return prijavaService.save(dto);
    }

    @PutMapping("/{id}")
    public PrijavaDTO update(@PathVariable Integer id, @RequestBody PrijavaDTO dto) {
        return prijavaService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        prijavaService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public PrijavaDTO findById(@PathVariable Integer id) {
        return prijavaService.findById(id);
    }

    @GetMapping
    public List<PrijavaDTO> findAll() {
        return prijavaService.findAll();
    }

    @GetMapping("/stranicenje")
    public Page<PrijavaDTO> findAll(Pageable pageable) {
        return prijavaService.findAll(pageable);
    }

    @GetMapping("/korisnik/{korisnikId}")
    public List<PrijavaDTO> findByKorisnik(@PathVariable Integer korisnikId) {
        return prijavaService.findByKorisnik(korisnikId);
    }

    @GetMapping("/termin/{terminId}")
    public List<PrijavaDTO> findByTermin(@PathVariable Integer terminId) {
        return prijavaService.findByTermin(terminId);
    }

    @GetMapping("/status/{status}")
    public List<PrijavaDTO> findByStatus(@PathVariable StatusPrijave status) {
        return prijavaService.findByStatus(status);
    }

    @PutMapping("/{id}/otkazi")
    public PrijavaDTO otkaziPrijavu(@PathVariable Integer id) {
        return prijavaService.otkaziPrijavu(id);
    }

    @PutMapping("/{id}/evidentiraj-uplatu")
    public PrijavaDTO evidentirajUplatu(@PathVariable Integer id) {
        return prijavaService.evidentirajUplatu(id);
    }

    @GetMapping("/pretraga")
    public List<PrijavaDTO> search(@RequestParam String keyword) {
        return prijavaService.search(keyword);
    }

    @GetMapping("/{id}/uplatnica")
    public ResponseEntity<byte[]> preuzmiUplatnicu(@PathVariable Integer id) {
        byte[] pdf = prijavaService.preuzmiUplatnicu(id);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=uplatnica-" + id + ".pdf")
                .body(pdf);
    }
}

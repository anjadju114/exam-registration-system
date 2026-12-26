package com.fon.prijava_prijemnog.controller;

import com.fon.prijava_prijemnog.dto.KorisnikDTO;
import com.fon.prijava_prijemnog.enums.TipKorisnika;
import com.fon.prijava_prijemnog.service.KorisnikService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/korisnici")
public class KorisnikController {

    @Autowired
    private KorisnikService korisnikService;

    @PostMapping("/registracija")
    public KorisnikDTO registruj(@Valid @RequestBody KorisnikDTO dto) {
        return korisnikService.registrujKandidata(dto);
    }

    @PostMapping("/prijava")
    public KorisnikDTO prijaviSe(@RequestParam String korisnickoIme, @RequestParam String lozinka, @RequestParam TipKorisnika tipKorisnika) {
        return korisnikService.prijaviSe(korisnickoIme, lozinka, tipKorisnika);
    }

    @PostMapping
    public KorisnikDTO save(@Valid @RequestBody KorisnikDTO dto) {
        return korisnikService.save(dto);
    }

    @PutMapping("/{id}")
    public KorisnikDTO update(@PathVariable Integer id, @RequestBody KorisnikDTO dto) {
        return korisnikService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        korisnikService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public KorisnikDTO findById(@PathVariable Integer id) {
        return korisnikService.findById(id);
    }

    @GetMapping
    public List<KorisnikDTO> findAll() {
        return korisnikService.findAll();
    }

    @GetMapping("/kandidati/stranicenje")
    public Page<KorisnikDTO> findKandidati(Pageable pageable) {
        return korisnikService.findKandidati(pageable);
    }

    @GetMapping("/kandidati/pretraga")
    public List<KorisnikDTO> search(@RequestParam String keyword) {
        return korisnikService.searchKandidati(keyword);
    }
}

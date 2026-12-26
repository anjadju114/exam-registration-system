package com.fon.prijava_prijemnog.service.impl;

import com.fon.prijava_prijemnog.converter.Converter;
import com.fon.prijava_prijemnog.dto.KorisnikDTO;
import com.fon.prijava_prijemnog.entity.Korisnik;
import com.fon.prijava_prijemnog.enums.TipKorisnika;
import com.fon.prijava_prijemnog.exception.BusinessException;
import com.fon.prijava_prijemnog.exception.NotFoundException;
import com.fon.prijava_prijemnog.repository.KorisnikRepository;
import com.fon.prijava_prijemnog.security.JwtUtil;
import com.fon.prijava_prijemnog.service.KorisnikService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class KorisnikServiceImpl implements KorisnikService {

    @Autowired
    private KorisnikRepository korisnikRepository;

    @Autowired
    @Qualifier("korisnikConverter")
    private Converter<Korisnik, KorisnikDTO> korisnikConverter;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public KorisnikDTO registrujKandidata(KorisnikDTO dto) {
        if (korisnikRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("Korisnik sa unetom email adresom vec postoji");
        }
        if (korisnikRepository.existsByKorisnickoIme(dto.getKorisnickoIme())) {
            throw new BusinessException("Korisnicko ime je vec zauzeto");
        }

        dto.setTipKorisnika(TipKorisnika.KANDIDAT);
        Korisnik k = korisnikConverter.toEntity(dto);
        k.setLozinka(passwordEncoder.encode(dto.getLozinka()));
        return korisnikConverter.toDTO(korisnikRepository.save(k));
    }

    @Override
    public KorisnikDTO prijaviSe(String korisnickoIme, String lozinka) {
        Korisnik k = korisnikRepository.findByKorisnickoIme(korisnickoIme)
                .orElseThrow(() -> new BusinessException("Pogresno korisnicko ime ili lozinka"));

        if (!proveriLozinku(lozinka, k)) {
            throw new BusinessException("Pogresno korisnicko ime ili lozinka");
        }

        KorisnikDTO dto = korisnikConverter.toDTO(k);
        dto.setToken(jwtUtil.generisiToken(k));
        return dto;
    }

    @Override
    public KorisnikDTO prijaviSe(String korisnickoIme, String lozinka, TipKorisnika tipKorisnika) {
        Korisnik k = korisnikRepository.findByKorisnickoImeAndTipKorisnika(korisnickoIme, tipKorisnika)
                .orElseThrow(() -> new BusinessException("Pogresno korisnicko ime ili lozinka"));

        if (!proveriLozinku(lozinka, k)) {
            throw new BusinessException("Pogresno korisnicko ime ili lozinka");
        }

        KorisnikDTO dto = korisnikConverter.toDTO(k);
        dto.setToken(jwtUtil.generisiToken(k));
        return dto;
    }

    private boolean proveriLozinku(String uneta, Korisnik k) {
        String sacuvana = k.getLozinka();

        if (sacuvana != null && (sacuvana.startsWith("$2a$") || sacuvana.startsWith("$2b$") || sacuvana.startsWith("$2y$"))) {
            return passwordEncoder.matches(uneta, sacuvana);
        }

        if (sacuvana != null && sacuvana.equals(uneta)) {
            k.setLozinka(passwordEncoder.encode(uneta));
            korisnikRepository.save(k);
            return true;
        }

        return false;
    }

    @Override
    public KorisnikDTO save(KorisnikDTO dto) {
        if (dto.getTipKorisnika() == null) {
            return registrujKandidata(dto);
        }
        if (korisnikRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("Korisnik sa unetom email adresom vec postoji");
        }
        if (korisnikRepository.existsByKorisnickoIme(dto.getKorisnickoIme())) {
            throw new BusinessException("Korisnicko ime je vec zauzeto");
        }
        Korisnik k = korisnikConverter.toEntity(dto);
        k.setLozinka(passwordEncoder.encode(dto.getLozinka()));
        return korisnikConverter.toDTO(korisnikRepository.save(k));
    }

    @Override
    public void delete(Integer id) {
        korisnikRepository.deleteById(id);
    }

    @Override
    public KorisnikDTO findById(Integer id) {
        Korisnik k = korisnikRepository.findById(id).orElseThrow(() -> new NotFoundException("Korisnik ne postoji"));
        return korisnikConverter.toDTO(k);
    }

    @Override
    public List<KorisnikDTO> findAll() {
        return korisnikRepository.findAll().stream().map(korisnikConverter::toDTO).collect(Collectors.toList());
    }

    @Override
    public Page<KorisnikDTO> findKandidati(Pageable pageable) {
        return korisnikRepository.findByTipKorisnika(TipKorisnika.KANDIDAT, pageable).map(korisnikConverter::toDTO);
    }

    @Override
    public List<KorisnikDTO> searchKandidati(String keyword) {
        return korisnikRepository.search(TipKorisnika.KANDIDAT, keyword)
                .stream().map(korisnikConverter::toDTO).collect(Collectors.toList());
    }

    @Override
    public Page<KorisnikDTO> searchKandidati(String keyword, Pageable pageable) {
        return korisnikRepository.search(TipKorisnika.KANDIDAT, keyword, pageable).map(korisnikConverter::toDTO);
    }

    @Override
    @Transactional
    public KorisnikDTO update(Integer id, KorisnikDTO dto) {
        Korisnik k = korisnikRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Korisnik ne postoji"));

        k.setIme(dto.getIme());
        k.setPrezime(dto.getPrezime());
        k.setEmail(dto.getEmail());

        if (dto.getLozinka() != null && !dto.getLozinka().isBlank()) {
            k.setLozinka(passwordEncoder.encode(dto.getLozinka()));
        }

        return korisnikConverter.toDTO(korisnikRepository.save(k));
    }
}

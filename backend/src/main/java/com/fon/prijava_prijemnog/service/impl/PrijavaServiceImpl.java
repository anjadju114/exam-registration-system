package com.fon.prijava_prijemnog.service.impl;

import com.fon.prijava_prijemnog.converter.Converter;
import com.fon.prijava_prijemnog.dto.PrijavaDTO;
import com.fon.prijava_prijemnog.entity.Korisnik;
import com.fon.prijava_prijemnog.entity.Prijava;
import com.fon.prijava_prijemnog.entity.StavkaPrijave;
import com.fon.prijava_prijemnog.entity.Termin;
import com.fon.prijava_prijemnog.enums.StatusPrijave;
import com.fon.prijava_prijemnog.exception.BusinessException;
import com.fon.prijava_prijemnog.exception.NotFoundException;
import com.fon.prijava_prijemnog.repository.KorisnikRepository;
import com.fon.prijava_prijemnog.repository.PrijavaRepository;
import com.fon.prijava_prijemnog.repository.TerminRepository;
import com.fon.prijava_prijemnog.service.KatalogService;
import com.fon.prijava_prijemnog.service.PrijavaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PrijavaServiceImpl implements PrijavaService {

    @Autowired
    private PrijavaRepository prijavaRepository;

    @Autowired
    private KorisnikRepository korisnikRepository;

    @Autowired
    private TerminRepository terminRepository;

    @Autowired
    private KatalogService katalogService;

    @Autowired
    @Qualifier("prijavaConverter")
    private Converter<Prijava, PrijavaDTO> prijavaConverter;

    @Autowired
    private EmailService emailService;

    @Autowired
    private UplatnicaPdfService uplatnicaPdfService;

    @Override
    @Transactional
    public PrijavaDTO save(PrijavaDTO dto) {

        if (dto.getKorisnikId() == null) {
            throw new BusinessException("Kandidat mora biti naveden");
        }
        if (dto.getTerminIds() == null || dto.getTerminIds().isEmpty()) {
            throw new BusinessException("Morate izabrati bar jedan termin");
        }

        Korisnik korisnik = korisnikRepository.findById(dto.getKorisnikId())
                .orElseThrow(() -> new NotFoundException("Kandidat ne postoji"));

        List<Termin> termini = terminRepository.findAllById(dto.getTerminIds());
        if (termini.size() != dto.getTerminIds().size()) {
            throw new BusinessException("Jedan ili vise izabranih termina ne postoji");
        }

        Prijava prijava = new Prijava();
        prijava.setKorisnik(korisnik);
        prijava.setDatumPrijave(LocalDateTime.now());
        prijava.setStatus(StatusPrijave.NA_CEKANJU);

        List<StavkaPrijave> stavke = new ArrayList<>();
        BigDecimal ukupnaCena = BigDecimal.ZERO;
        for (Termin t : termini) {
            BigDecimal cena = katalogService.nadjiCenu(t.getVrstaIspita());

            StavkaPrijave stavka = new StavkaPrijave();
            stavka.setTermin(t);
            stavka.setCena(cena);
            stavka.setPrijava(prijava);
            stavke.add(stavka);

            ukupnaCena = ukupnaCena.add(cena);
        }

        prijava.setStavke(stavke);
        prijava.setUkupnaCena(ukupnaCena);

        prijava = prijavaRepository.save(prijava);

        PrijavaDTO rezultat = prijavaConverter.toDTO(prijava);
        emailService.posaljiUplatnicu(rezultat);

        return rezultat;
    }

    @Override
    public void delete(Integer id) {
        prijavaRepository.deleteById(id);
    }

    @Override
    public PrijavaDTO findById(Integer id) {
        Prijava p = prijavaRepository.findById(id).orElseThrow(() -> new NotFoundException("Prijava ne postoji"));
        return prijavaConverter.toDTO(p);
    }

    @Override
    public List<PrijavaDTO> findAll() {
        return prijavaRepository.findAll().stream().map(prijavaConverter::toDTO).collect(Collectors.toList());
    }

    @Override
    public Page<PrijavaDTO> findAll(Pageable pageable) {
        return prijavaRepository.findAll(pageable).map(prijavaConverter::toDTO);
    }

    @Override
    public List<PrijavaDTO> findByKorisnik(Integer korisnikId) {
        return prijavaRepository.findByKorisnik_KorisnikId(korisnikId)
                .stream().map(prijavaConverter::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<PrijavaDTO> findByTermin(Integer terminId) {
        return prijavaRepository.findDistinctByStavke_Termin_TerminId(terminId)
                .stream().map(prijavaConverter::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<PrijavaDTO> findByStatus(StatusPrijave status) {
        return prijavaRepository.findByStatus(status)
                .stream().map(prijavaConverter::toDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public PrijavaDTO otkaziPrijavu(Integer prijavaId) {
        Prijava p = prijavaRepository.findById(prijavaId)
                .orElseThrow(() -> new NotFoundException("Prijava ne postoji"));

        if (p.getStatus() != StatusPrijave.NA_CEKANJU) {
            throw new BusinessException("Prijavu nije moguce otkazati jer je uplata vec evidentirana");
        }

        p.setStatus(StatusPrijave.OTKAZANA);
        return prijavaConverter.toDTO(prijavaRepository.save(p));
    }

    @Override
    @Transactional
    public PrijavaDTO evidentirajUplatu(Integer prijavaId) {
        Prijava p = prijavaRepository.findById(prijavaId)
                .orElseThrow(() -> new NotFoundException("Prijava ne postoji"));

        if (p.getStatus() == StatusPrijave.OTKAZANA) {
            throw new BusinessException("Prijava je otkazana, nije moguce evidentirati uplatu");
        }

        p.setStatus(StatusPrijave.PRIJAVLJEN);
        return prijavaConverter.toDTO(prijavaRepository.save(p));
    }

    @Override
    public byte[] preuzmiUplatnicu(Integer prijavaId) {
        PrijavaDTO dto = findById(prijavaId);
        return uplatnicaPdfService.generisiUplatnicu(dto);
    }

    @Override
    public List<PrijavaDTO> search(String keyword) {
        return prijavaRepository.findByKorisnik_ImeContainingIgnoreCaseOrKorisnik_PrezimeContainingIgnoreCase(keyword, keyword)
                .stream().map(prijavaConverter::toDTO).collect(Collectors.toList());
    }

    @Override
    public Page<PrijavaDTO> search(String keyword, Pageable pageable) {
        return prijavaRepository.findByKorisnik_ImeContainingIgnoreCaseOrKorisnik_PrezimeContainingIgnoreCase(keyword, keyword, pageable)
                .map(prijavaConverter::toDTO);
    }

    @Override
    @Transactional
    public PrijavaDTO update(Integer id, PrijavaDTO dto) {
        Prijava p = prijavaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Prijava ne postoji"));

        if (dto.getTerminIds() != null && !dto.getTerminIds().isEmpty()) {
            List<Termin> termini = terminRepository.findAllById(dto.getTerminIds());

            p.getStavke().clear();
            BigDecimal ukupnaCena = BigDecimal.ZERO;
            for (Termin t : termini) {
                BigDecimal cena = katalogService.nadjiCenu(t.getVrstaIspita());

                StavkaPrijave stavka = new StavkaPrijave();
                stavka.setTermin(t);
                stavka.setCena(cena);
                stavka.setPrijava(p);
                p.getStavke().add(stavka);

                ukupnaCena = ukupnaCena.add(cena);
            }
            p.setUkupnaCena(ukupnaCena);
        }

        return prijavaConverter.toDTO(prijavaRepository.save(p));
    }
}

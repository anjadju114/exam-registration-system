package com.fon.prijava_prijemnog.service.impl;

import com.fon.prijava_prijemnog.converter.Converter;
import com.fon.prijava_prijemnog.dto.KatalogDTO;
import com.fon.prijava_prijemnog.dto.StavkaKatalogaDTO;
import com.fon.prijava_prijemnog.entity.Katalog;
import com.fon.prijava_prijemnog.entity.StavkaKataloga;
import com.fon.prijava_prijemnog.enums.VrstaIspita;
import com.fon.prijava_prijemnog.exception.BusinessException;
import com.fon.prijava_prijemnog.exception.NotFoundException;
import com.fon.prijava_prijemnog.repository.KatalogRepository;
import com.fon.prijava_prijemnog.service.KatalogService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class KatalogServiceImpl implements KatalogService {

    @Autowired
    private KatalogRepository katalogRepository;

    @Autowired
    @Qualifier("katalogConverter")
    private Converter<Katalog, KatalogDTO> katalogConverter;

    @Override
    @Transactional
    public KatalogDTO save(KatalogDTO dto) {
        validirajDatume(dto);
        validirajStavke(dto);

        Katalog k = katalogConverter.toEntity(dto);

        List<StavkaKataloga> stavke = new ArrayList<>();
        for (StavkaKatalogaDTO s : dto.getStavkeDTO()) {
            StavkaKataloga stavka = new StavkaKataloga();
            stavka.setCena(s.getCena());
            stavka.setVrstaIspita(s.getVrstaIspita());
            stavka.setKatalog(k);
            stavke.add(stavka);
        }
        k.setStavke(stavke);

        return katalogConverter.toDTO(katalogRepository.save(k));
    }

    @Override
    @Transactional
    public KatalogDTO update(Integer id, KatalogDTO dto) {
        validirajDatume(dto);
        validirajStavke(dto);

        Katalog k = katalogRepository.findById(id).orElseThrow(() -> new NotFoundException("Katalog ne postoji"));

        k.setNaziv(dto.getNaziv());
        k.setDatumOd(dto.getDatumOd());
        k.setDatumDo(dto.getDatumDo());

        k.getStavke().clear();
        for (StavkaKatalogaDTO s : dto.getStavkeDTO()) {
            StavkaKataloga stavka = new StavkaKataloga();
            stavka.setCena(s.getCena());
            stavka.setVrstaIspita(s.getVrstaIspita());
            stavka.setKatalog(k);
            k.getStavke().add(stavka);
        }

        return katalogConverter.toDTO(katalogRepository.save(k));
    }

    @Override
    public void delete(Integer id) {
        if (!katalogRepository.existsById(id)) {
            throw new NotFoundException("Katalog ne postoji");
        }
        katalogRepository.deleteById(id);
    }

    @Override
    public KatalogDTO findById(Integer id) {
        Katalog k = katalogRepository.findById(id).orElseThrow(() -> new NotFoundException("Katalog ne postoji"));
        return katalogConverter.toDTO(k);
    }

    @Override
    public List<KatalogDTO> findAll() {
        return katalogRepository.findAll().stream().map(katalogConverter::toDTO).collect(Collectors.toList());
    }

    @Override
    public KatalogDTO findVazeciKatalog() {
        Katalog k = katalogRepository
                .findVaziNaDatum(LocalDate.now())
                .or(() -> katalogRepository.findFirstByOrderByDatumOdDesc())
                .orElseThrow(() -> new NotFoundException("Katalog nije definisan"));

        return katalogConverter.toDTO(k);
    }

    @Override
    public BigDecimal nadjiCenu(VrstaIspita vrstaIspita) {
        KatalogDTO vazeci = findVazeciKatalog();

        return vazeci.getStavkeDTO().stream()
                .filter(s -> s.getVrstaIspita() == vrstaIspita)
                .map(StavkaKatalogaDTO::getCena)
                .findFirst()
                .orElseThrow(() -> new BusinessException("Cena za vrstu ispita " + vrstaIspita + " nije definisana u vazecem katalogu"));
    }

    private void validirajDatume(KatalogDTO dto) {
        if (dto.getDatumOd() != null && dto.getDatumDo() != null && dto.getDatumDo().isBefore(dto.getDatumOd())) {
            throw new BusinessException("Datum do kada cenovnik vazi ne moze biti pre datuma od kada vazi");
        }
    }

    private void validirajStavke(KatalogDTO dto) {
        if (dto.getStavkeDTO() == null || dto.getStavkeDTO().isEmpty()) {
            throw new BusinessException("Cenovnik mora sadrzati cenu za svaku vrstu ispita");
        }

        List<VrstaIspita> definisane = dto.getStavkeDTO().stream()
                .map(StavkaKatalogaDTO::getVrstaIspita)
                .collect(Collectors.toList());

        for (VrstaIspita vrsta : Arrays.asList(VrstaIspita.values())) {
            if (!definisane.contains(vrsta)) {
                throw new BusinessException("Cenovnik mora sadrzati cenu za vrstu ispita: " + vrsta);
            }
        }
    }
}

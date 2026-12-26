package com.fon.prijava_prijemnog.converter.impl;

import com.fon.prijava_prijemnog.converter.Converter;
import com.fon.prijava_prijemnog.dto.TerminDTO;
import com.fon.prijava_prijemnog.entity.Katalog;
import com.fon.prijava_prijemnog.entity.StavkaKataloga;
import com.fon.prijava_prijemnog.entity.Termin;
import com.fon.prijava_prijemnog.repository.KatalogRepository;
import java.time.LocalDate;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service(value = "terminConverter")
public class TerminConverter implements Converter<Termin, TerminDTO> {

    @Autowired
    private KatalogRepository katalogRepository;

    @Override
    public TerminDTO toDTO(Termin entity) {

        if (entity == null) {
            return null;
        }

        TerminDTO dto = new TerminDTO();
        dto.setTerminId(entity.getTerminId());
        dto.setDatum(entity.getDatum());
        dto.setVremePocetka(entity.getVremePocetka());
        dto.setVrstaIspita(entity.getVrstaIspita());
        dto.setAdresa(entity.getAdresa());

        Optional<Katalog> vazeciKatalog = katalogRepository
                .findVaziNaDatum(LocalDate.now())
                .or(katalogRepository::findFirstByOrderByDatumOdDesc);

        vazeciKatalog.ifPresent(katalog -> katalog.getStavke().stream()
                .filter(s -> s.getVrstaIspita() == entity.getVrstaIspita())
                .findFirst()
                .map(StavkaKataloga::getCena)
                .ifPresent(dto::setCena));

        return dto;
    }

    @Override
    public Termin toEntity(TerminDTO dto) {

        if (dto == null) {
            return null;
        }

        Termin t = new Termin();

        t.setTerminId(dto.getTerminId());
        t.setDatum(dto.getDatum());
        t.setVremePocetka(dto.getVremePocetka());
        t.setVrstaIspita(dto.getVrstaIspita());
        t.setAdresa(dto.getAdresa());

        return t;
    }
}

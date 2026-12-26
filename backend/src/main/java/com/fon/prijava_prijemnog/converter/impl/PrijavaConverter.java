package com.fon.prijava_prijemnog.converter.impl;

import com.fon.prijava_prijemnog.converter.Converter;
import com.fon.prijava_prijemnog.dto.KorisnikDTO;
import com.fon.prijava_prijemnog.dto.PrijavaDTO;
import com.fon.prijava_prijemnog.dto.StavkaPrijaveDTO;
import com.fon.prijava_prijemnog.entity.Korisnik;
import com.fon.prijava_prijemnog.entity.Prijava;
import com.fon.prijava_prijemnog.entity.StavkaPrijave;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service(value = "prijavaConverter")
public class PrijavaConverter implements Converter<Prijava, PrijavaDTO> {

    @Autowired
    @Qualifier("korisnikConverter")
    private Converter<Korisnik, KorisnikDTO> korisnikConverter;

    @Autowired
    @Qualifier("stavkaPrijaveConverter")
    private Converter<StavkaPrijave, StavkaPrijaveDTO> stavkaPrijaveConverter;

    @Override
    public PrijavaDTO toDTO(Prijava entity) {

        if (entity == null) {
            return null;
        }

        PrijavaDTO dto = new PrijavaDTO();
        dto.setPrijavaId(entity.getPrijavaId());
        dto.setDatumPrijave(entity.getDatumPrijave());
        dto.setUkupnaCena(entity.getUkupnaCena());
        dto.setStatus(entity.getStatus());

        if (entity.getKorisnik() != null) {
            dto.setKorisnikDTO(korisnikConverter.toDTO(entity.getKorisnik()));
            dto.setKorisnikId(entity.getKorisnik().getKorisnikId());
        }

        if (entity.getStavke() != null) {
            dto.setStavkeDTO(entity.getStavke().stream()
                    .map(stavkaPrijaveConverter::toDTO)
                    .collect(Collectors.toList()));
        }

        return dto;
    }

    @Override
    public Prijava toEntity(PrijavaDTO dto) {

        if (dto == null) {
            return null;
        }

        Prijava p = new Prijava();
        p.setPrijavaId(dto.getPrijavaId());
        p.setDatumPrijave(dto.getDatumPrijave());
        p.setUkupnaCena(dto.getUkupnaCena());
        p.setStatus(dto.getStatus());

        return p;
    }
}

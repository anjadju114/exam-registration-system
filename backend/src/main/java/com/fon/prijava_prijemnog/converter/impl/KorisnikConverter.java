package com.fon.prijava_prijemnog.converter.impl;

import com.fon.prijava_prijemnog.converter.Converter;
import com.fon.prijava_prijemnog.dto.KorisnikDTO;
import com.fon.prijava_prijemnog.entity.Korisnik;
import org.springframework.stereotype.Service;

@Service(value = "korisnikConverter")
public class KorisnikConverter implements Converter<Korisnik, KorisnikDTO> {

    @Override
    public KorisnikDTO toDTO(Korisnik entity) {

        if (entity == null) {
            return null;
        }

        KorisnikDTO dto = new KorisnikDTO();
        dto.setKorisnikId(entity.getKorisnikId());
        dto.setIme(entity.getIme());
        dto.setPrezime(entity.getPrezime());
        dto.setEmail(entity.getEmail());
        dto.setKorisnickoIme(entity.getKorisnickoIme());
        dto.setLozinka(entity.getLozinka());
        dto.setTipKorisnika(entity.getTipKorisnika());

        return dto;
    }

    @Override
    public Korisnik toEntity(KorisnikDTO dto) {

        if (dto == null) {
            return null;
        }

        Korisnik k = new Korisnik();
        k.setKorisnikId(dto.getKorisnikId());
        k.setIme(dto.getIme());
        k.setPrezime(dto.getPrezime());
        k.setEmail(dto.getEmail());
        k.setKorisnickoIme(dto.getKorisnickoIme());
        k.setLozinka(dto.getLozinka());
        k.setTipKorisnika(dto.getTipKorisnika());

        return k;
    }
}

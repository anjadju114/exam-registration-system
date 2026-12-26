package com.fon.prijava_prijemnog.converter.impl;

import com.fon.prijava_prijemnog.converter.Converter;
import com.fon.prijava_prijemnog.dto.KatalogDTO;
import com.fon.prijava_prijemnog.dto.StavkaKatalogaDTO;
import com.fon.prijava_prijemnog.entity.Katalog;
import com.fon.prijava_prijemnog.entity.StavkaKataloga;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service(value = "katalogConverter")
public class KatalogConverter implements Converter<Katalog, KatalogDTO> {

    @Autowired
    @Qualifier("stavkaKatalogaConverter")
    private Converter<StavkaKataloga, StavkaKatalogaDTO> stavkaKatalogaConverter;

    @Override
    public KatalogDTO toDTO(Katalog entity) {

        if (entity == null) {
            return null;
        }

        KatalogDTO dto = new KatalogDTO();
        dto.setKatalogId(entity.getKatalogId());
        dto.setNaziv(entity.getNaziv());
        dto.setDatumOd(entity.getDatumOd());
        dto.setDatumDo(entity.getDatumDo());

        if (entity.getStavke() != null) {
            dto.setStavkeDTO(entity.getStavke().stream()
                    .map(stavkaKatalogaConverter::toDTO)
                    .collect(Collectors.toList()));
        }

        return dto;
    }

    @Override
    public Katalog toEntity(KatalogDTO dto) {

        if (dto == null) {
            return null;
        }

        Katalog k = new Katalog();
        k.setKatalogId(dto.getKatalogId());
        k.setNaziv(dto.getNaziv());
        k.setDatumOd(dto.getDatumOd());
        k.setDatumDo(dto.getDatumDo());

        return k;
    }
}

package com.fon.prijava_prijemnog.converter.impl;

import com.fon.prijava_prijemnog.converter.Converter;
import com.fon.prijava_prijemnog.dto.StavkaKatalogaDTO;
import com.fon.prijava_prijemnog.entity.StavkaKataloga;
import org.springframework.stereotype.Service;

@Service(value = "stavkaKatalogaConverter")
public class StavkaKatalogaConverter implements Converter<StavkaKataloga, StavkaKatalogaDTO> {

    @Override
    public StavkaKatalogaDTO toDTO(StavkaKataloga entity) {

        if (entity == null) {
            return null;
        }

        StavkaKatalogaDTO dto = new StavkaKatalogaDTO();
        dto.setStavkaKatalogaId(entity.getStavkaKatalogaId());
        dto.setCena(entity.getCena());
        dto.setVrstaIspita(entity.getVrstaIspita());

        if (entity.getKatalog() != null) {
            dto.setKatalogId(entity.getKatalog().getKatalogId());
        }

        return dto;
    }

    @Override
    public StavkaKataloga toEntity(StavkaKatalogaDTO dto) {

        if (dto == null) {
            return null;
        }

        StavkaKataloga s = new StavkaKataloga();
        s.setStavkaKatalogaId(dto.getStavkaKatalogaId());
        s.setCena(dto.getCena());
        s.setVrstaIspita(dto.getVrstaIspita());
        
        return s;
    }
}

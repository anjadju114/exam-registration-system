package com.fon.prijava_prijemnog.converter.impl;

import com.fon.prijava_prijemnog.converter.Converter;
import com.fon.prijava_prijemnog.dto.StavkaPrijaveDTO;
import com.fon.prijava_prijemnog.dto.TerminDTO;
import com.fon.prijava_prijemnog.entity.StavkaPrijave;
import com.fon.prijava_prijemnog.entity.Termin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service(value = "stavkaPrijaveConverter")
public class StavkaPrijaveConverter implements Converter<StavkaPrijave, StavkaPrijaveDTO> {

    @Autowired
    @Qualifier("terminConverter")
    private Converter<Termin, TerminDTO> terminConverter;

    @Override
    public StavkaPrijaveDTO toDTO(StavkaPrijave entity) {

        if (entity == null) {
            return null;
        }

        StavkaPrijaveDTO dto = new StavkaPrijaveDTO();
        dto.setStavkaPrijaveId(entity.getStavkaPrijaveId());
        dto.setCena(entity.getCena());

        if (entity.getTermin() != null) {
            dto.setTerminDTO(terminConverter.toDTO(entity.getTermin()));
            dto.setTerminId(entity.getTermin().getTerminId());
        }

        return dto;
    }

    @Override
    public StavkaPrijave toEntity(StavkaPrijaveDTO dto) {

        if (dto == null) {
            return null;
        }

        StavkaPrijave s = new StavkaPrijave();
        s.setStavkaPrijaveId(dto.getStavkaPrijaveId());
        s.setCena(dto.getCena());

        return s;
    }
}

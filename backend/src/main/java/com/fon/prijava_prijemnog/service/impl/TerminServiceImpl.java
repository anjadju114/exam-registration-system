package com.fon.prijava_prijemnog.service.impl;

import com.fon.prijava_prijemnog.converter.Converter;
import com.fon.prijava_prijemnog.dto.TerminDTO;
import com.fon.prijava_prijemnog.entity.Prijava;
import com.fon.prijava_prijemnog.entity.Termin;
import com.fon.prijava_prijemnog.enums.VrstaIspita;
import com.fon.prijava_prijemnog.exception.BusinessException;
import com.fon.prijava_prijemnog.exception.NotFoundException;
import com.fon.prijava_prijemnog.repository.PrijavaRepository;
import com.fon.prijava_prijemnog.repository.TerminRepository;
import com.fon.prijava_prijemnog.service.TerminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TerminServiceImpl implements TerminService {

    @Autowired
    private TerminRepository terminRepository;

    @Autowired
    private PrijavaRepository prijavaRepository;

    @Autowired
    @Qualifier("terminConverter")
    private Converter<Termin, TerminDTO> terminConverter;

    @Override
    public TerminDTO save(TerminDTO dto) {
        Termin t = terminConverter.toEntity(dto);
        return terminConverter.toDTO(terminRepository.save(t));
    }

    @Override
    public TerminDTO update(Integer id, TerminDTO dto) {
        Termin t = terminRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Termin ne postoji"));

        t.setDatum(dto.getDatum());
        t.setVremePocetka(dto.getVremePocetka());
        t.setVrstaIspita(dto.getVrstaIspita());
        t.setAdresa(dto.getAdresa());

        return terminConverter.toDTO(terminRepository.save(t));
    }

    @Override
    public void delete(Integer id) {
        if (!terminRepository.existsById(id)) {
            throw new NotFoundException("Termin ne postoji");
        }

        List<Prijava> povezanePrijave = prijavaRepository.findDistinctByStavke_Termin_TerminId(id);

        if (!povezanePrijave.isEmpty()) {
            throw new BusinessException(
                    "Termin ne moze biti obrisan jer postoje prijave kandidata za njega " +
                    "(ukljucujuci i otkazane).");
        }

        terminRepository.deleteById(id);
    }

    @Override
    public TerminDTO findById(Integer id) {
        Termin t = terminRepository.findById(id).orElseThrow(() -> new NotFoundException("Termin ne postoji"));
        return terminConverter.toDTO(t);
    }

    @Override
    public List<TerminDTO> findAll() {
        return terminRepository.findAll().stream().map(terminConverter::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<TerminDTO> findByVrstaIspita(VrstaIspita vrstaIspita) {
        return terminRepository.findByVrstaIspita(vrstaIspita).stream().map(terminConverter::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<TerminDTO> findRaspolozivi() {
        return terminRepository.findByDatumGreaterThanEqualOrderByDatumAscVremePocetkaAsc(LocalDate.now())
                .stream().map(terminConverter::toDTO).collect(Collectors.toList());
    }
}

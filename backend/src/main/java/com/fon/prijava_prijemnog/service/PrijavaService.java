package com.fon.prijava_prijemnog.service;

import com.fon.prijava_prijemnog.dto.PrijavaDTO;
import com.fon.prijava_prijemnog.enums.StatusPrijave;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PrijavaService extends CrudService<PrijavaDTO, Integer> {

    List<PrijavaDTO> findByKorisnik(Integer korisnikId);

    List<PrijavaDTO> findByTermin(Integer terminId);

    List<PrijavaDTO> findByStatus(StatusPrijave status);

    PrijavaDTO otkaziPrijavu(Integer prijavaId);

    PrijavaDTO evidentirajUplatu(Integer prijavaId);

    byte[] preuzmiUplatnicu(Integer prijavaId);

    List<PrijavaDTO> search(String keyword);

    Page<PrijavaDTO> search(String keyword, Pageable pageable);

    Page<PrijavaDTO> findAll(Pageable pageable);
}

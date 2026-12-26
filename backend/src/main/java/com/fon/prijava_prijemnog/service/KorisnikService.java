package com.fon.prijava_prijemnog.service;

import com.fon.prijava_prijemnog.dto.KorisnikDTO;
import com.fon.prijava_prijemnog.enums.TipKorisnika;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface KorisnikService extends CrudService<KorisnikDTO, Integer> {

    KorisnikDTO registrujKandidata(KorisnikDTO dto);

    KorisnikDTO prijaviSe(String korisnickoIme, String lozinka);

    KorisnikDTO prijaviSe(String korisnickoIme, String lozinka, TipKorisnika tipKorisnika);

    List<KorisnikDTO> searchKandidati(String keyword);

    Page<KorisnikDTO> searchKandidati(String keyword, Pageable pageable);

    Page<KorisnikDTO> findKandidati(Pageable pageable);
}

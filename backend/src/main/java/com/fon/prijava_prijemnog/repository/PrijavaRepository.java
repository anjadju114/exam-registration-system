package com.fon.prijava_prijemnog.repository;

import com.fon.prijava_prijemnog.entity.Prijava;
import com.fon.prijava_prijemnog.enums.StatusPrijave;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrijavaRepository extends JpaRepository<Prijava, Integer> {

    List<Prijava> findByKorisnik_KorisnikId(Integer korisnikId);

    List<Prijava> findDistinctByStavke_Termin_TerminId(Integer terminId);

    List<Prijava> findByStatus(StatusPrijave status);

    Page<Prijava> findByStatus(StatusPrijave status, Pageable pageable);

    List<Prijava> findByKorisnik_ImeContainingIgnoreCaseOrKorisnik_PrezimeContainingIgnoreCase(String ime, String prezime);

    Page<Prijava> findByKorisnik_ImeContainingIgnoreCaseOrKorisnik_PrezimeContainingIgnoreCase(String ime, String prezime, Pageable pageable);
}

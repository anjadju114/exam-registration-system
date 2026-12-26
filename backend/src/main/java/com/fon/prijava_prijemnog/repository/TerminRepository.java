package com.fon.prijava_prijemnog.repository;

import com.fon.prijava_prijemnog.entity.Termin;
import com.fon.prijava_prijemnog.enums.VrstaIspita;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TerminRepository extends JpaRepository<Termin, Integer> {

    List<Termin> findByVrstaIspita(VrstaIspita vrstaIspita);

    List<Termin> findByDatumGreaterThanEqualOrderByDatumAscVremePocetkaAsc(LocalDate datum);

    Page<Termin> findByVrstaIspita(VrstaIspita vrstaIspita, Pageable pageable);
}

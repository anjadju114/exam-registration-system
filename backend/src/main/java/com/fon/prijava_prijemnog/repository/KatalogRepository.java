package com.fon.prijava_prijemnog.repository;

import com.fon.prijava_prijemnog.entity.Katalog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface KatalogRepository extends JpaRepository<Katalog, Integer> {

    @Query("SELECT k FROM Katalog k WHERE k.datumOd <= :datum AND (k.datumDo IS NULL OR k.datumDo >= :datum) ORDER BY k.datumOd DESC")
    Optional<Katalog> findVaziNaDatum(@Param("datum") LocalDate datum);

    Optional<Katalog> findFirstByOrderByDatumOdDesc();
}

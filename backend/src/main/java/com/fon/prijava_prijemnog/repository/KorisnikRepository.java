package com.fon.prijava_prijemnog.repository;

import com.fon.prijava_prijemnog.entity.Korisnik;
import com.fon.prijava_prijemnog.enums.TipKorisnika;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface KorisnikRepository extends JpaRepository<Korisnik, Integer> {

    boolean existsByEmail(String email);

    boolean existsByKorisnickoIme(String korisnickoIme);

    Optional<Korisnik> findByKorisnickoIme(String korisnickoIme);

    Optional<Korisnik> findByKorisnickoImeAndTipKorisnika(String korisnickoIme, TipKorisnika tipKorisnika);

    @Query("SELECT k FROM Korisnik k WHERE k.tipKorisnika = :tip "
            + "AND (LOWER(k.ime) LIKE LOWER(CONCAT('%', :keyword, '%')) "
            + "OR LOWER(k.prezime) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    List<Korisnik> search(@Param("tip") TipKorisnika tip, @Param("keyword") String keyword);

    @Query("SELECT k FROM Korisnik k WHERE k.tipKorisnika = :tip "
            + "AND (LOWER(k.ime) LIKE LOWER(CONCAT('%', :keyword, '%')) "
            + "OR LOWER(k.prezime) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Korisnik> search(@Param("tip") TipKorisnika tip, @Param("keyword") String keyword, Pageable pageable);

    Page<Korisnik> findByTipKorisnika(TipKorisnika tipKorisnika, Pageable pageable);

    List<Korisnik> findByTipKorisnika(TipKorisnika tipKorisnika);
}

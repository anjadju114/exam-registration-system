package com.fon.prijava_prijemnog.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "katalog")
@NoArgsConstructor
@AllArgsConstructor
public class Katalog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "katalog_id")
    private Integer katalogId;

    @Column(name = "naziv", nullable = false, length = 100)
    private String naziv;

    @Column(name = "datum_od", nullable = false)
    private LocalDate datumOd;

    @Column(name = "datum_do", nullable = false)
    private LocalDate datumDo;

    @OneToMany(mappedBy = "katalog", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<StavkaKataloga> stavke = new ArrayList<>();

    public Integer getKatalogId() {
        return katalogId;
    }

    public void setKatalogId(Integer katalogId) {
        this.katalogId = katalogId;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public LocalDate getDatumOd() {
        return datumOd;
    }

    public void setDatumOd(LocalDate datumOd) {
        this.datumOd = datumOd;
    }

    public LocalDate getDatumDo() {
        return datumDo;
    }

    public void setDatumDo(LocalDate datumDo) {
        this.datumDo = datumDo;
    }

    public List<StavkaKataloga> getStavke() {
        return stavke;
    }

    public void setStavke(List<StavkaKataloga> stavke) {
        this.stavke = stavke;
    }

}

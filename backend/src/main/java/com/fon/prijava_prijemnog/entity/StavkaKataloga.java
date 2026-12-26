package com.fon.prijava_prijemnog.entity;

import com.fon.prijava_prijemnog.enums.VrstaIspita;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "stavka_kataloga")
@NoArgsConstructor
@AllArgsConstructor
public class StavkaKataloga {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "stavka_kataloga_id")
    private Integer stavkaKatalogaId;

    @Column(name = "cena", nullable = false)
    private BigDecimal cena;

    @Enumerated(EnumType.STRING)
    @Column(name = "vrsta_ispita", nullable = false)
    private VrstaIspita vrstaIspita;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "katalog_id", nullable = false)
    private Katalog katalog;

    public Integer getStavkaKatalogaId() {
        return stavkaKatalogaId;
    }

    public void setStavkaKatalogaId(Integer stavkaKatalogaId) {
        this.stavkaKatalogaId = stavkaKatalogaId;
    }

    public BigDecimal getCena() {
        return cena;
    }

    public void setCena(BigDecimal cena) {
        this.cena = cena;
    }

    public VrstaIspita getVrstaIspita() {
        return vrstaIspita;
    }

    public void setVrstaIspita(VrstaIspita vrstaIspita) {
        this.vrstaIspita = vrstaIspita;
    }

    public Katalog getKatalog() {
        return katalog;
    }

    public void setKatalog(Katalog katalog) {
        this.katalog = katalog;
    }

}

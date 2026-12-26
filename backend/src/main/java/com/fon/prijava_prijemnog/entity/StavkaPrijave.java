package com.fon.prijava_prijemnog.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "stavka_prijave")
@NoArgsConstructor
@AllArgsConstructor
public class StavkaPrijave {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "stavka_prijave_id")
    private Integer stavkaPrijaveId;

    @Column(name = "cena", nullable = false)
    private BigDecimal cena;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prijava_id", nullable = false)
    private Prijava prijava;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "termin_id", nullable = false)
    private Termin termin;

    public Integer getStavkaPrijaveId() {
        return stavkaPrijaveId;
    }

    public void setStavkaPrijaveId(Integer stavkaPrijaveId) {
        this.stavkaPrijaveId = stavkaPrijaveId;
    }

    public BigDecimal getCena() {
        return cena;
    }

    public void setCena(BigDecimal cena) {
        this.cena = cena;
    }

    public Prijava getPrijava() {
        return prijava;
    }

    public void setPrijava(Prijava prijava) {
        this.prijava = prijava;
    }

    public Termin getTermin() {
        return termin;
    }

    public void setTermin(Termin termin) {
        this.termin = termin;
    }

}

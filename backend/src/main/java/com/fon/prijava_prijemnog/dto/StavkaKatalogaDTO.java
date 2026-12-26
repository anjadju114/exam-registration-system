package com.fon.prijava_prijemnog.dto;

import com.fon.prijava_prijemnog.enums.VrstaIspita;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class StavkaKatalogaDTO {

    private Integer stavkaKatalogaId;

    @NotNull(message = "Cena je obavezna")
    @DecimalMin(value = "0.0", message = "Cena ne moze biti negativna")
    private BigDecimal cena;

    @NotNull(message = "Vrsta ispita je obavezna za svaku stavku cenovnika")
    private VrstaIspita vrstaIspita;

    private Integer katalogId;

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

    public Integer getKatalogId() {
        return katalogId;
    }

    public void setKatalogId(Integer katalogId) {
        this.katalogId = katalogId;
    }

}

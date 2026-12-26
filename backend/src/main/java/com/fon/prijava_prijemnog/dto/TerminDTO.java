package com.fon.prijava_prijemnog.dto;

import com.fon.prijava_prijemnog.enums.VrstaIspita;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class TerminDTO {

    private Integer terminId;

    @NotNull(message = "Datum termina je obavezan")
    private LocalDate datum;

    @NotNull(message = "Vreme pocetka je obavezno")
    private LocalTime vremePocetka;

    @NotNull(message = "Vrsta ispita je obavezna")
    private VrstaIspita vrstaIspita;

    @NotBlank(message = "Adresa je obavezna")
    @Size(max = 255, message = "Adresa moze imati najvise 255 karaktera")
    private String adresa;

    private BigDecimal cena;

    public Integer getTerminId() {
        return terminId;
    }

    public void setTerminId(Integer terminId) {
        this.terminId = terminId;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    public LocalTime getVremePocetka() {
        return vremePocetka;
    }

    public void setVremePocetka(LocalTime vremePocetka) {
        this.vremePocetka = vremePocetka;
    }

    public VrstaIspita getVrstaIspita() {
        return vrstaIspita;
    }

    public void setVrstaIspita(VrstaIspita vrstaIspita) {
        this.vrstaIspita = vrstaIspita;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    public BigDecimal getCena() {
        return cena;
    }

    public void setCena(BigDecimal cena) {
        this.cena = cena;
    }

}

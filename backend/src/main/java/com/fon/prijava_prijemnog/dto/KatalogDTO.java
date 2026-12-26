package com.fon.prijava_prijemnog.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class KatalogDTO {

    private Integer katalogId;

    @NotBlank(message = "Naziv cenovnika je obavezan")
    @Size(max = 100, message = "Naziv cenovnika moze imati najvise 100 karaktera")
    private String naziv;

    @NotNull(message = "Datum od kada cenovnik vazi je obavezan")
    private LocalDate datumOd;

    @NotNull(message = "Datum do kada cenovnik vazi je obavezan")
    private LocalDate datumDo;

    @Valid
    private List<StavkaKatalogaDTO> stavkeDTO;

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

    public List<StavkaKatalogaDTO> getStavkeDTO() {
        return stavkeDTO;
    }

    public void setStavkeDTO(List<StavkaKatalogaDTO> stavkeDTO) {
        this.stavkeDTO = stavkeDTO;
    }

}

package com.fon.prijava_prijemnog.dto;

import com.fon.prijava_prijemnog.enums.StatusPrijave;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class PrijavaDTO {

    private Integer prijavaId;
    private LocalDateTime datumPrijave;
    private BigDecimal ukupnaCena;
    private StatusPrijave status;

    private KorisnikDTO korisnikDTO;
    private List<StavkaPrijaveDTO> stavkeDTO;

    @NotNull(message = "Kandidat mora biti naveden")
    private Integer korisnikId;

    @NotEmpty(message = "Morate izabrati bar jedan termin")
    private List<Integer> terminIds;

    public Integer getPrijavaId() {
        return prijavaId;
    }

    public void setPrijavaId(Integer prijavaId) {
        this.prijavaId = prijavaId;
    }

    public LocalDateTime getDatumPrijave() {
        return datumPrijave;
    }

    public void setDatumPrijave(LocalDateTime datumPrijave) {
        this.datumPrijave = datumPrijave;
    }

    public BigDecimal getUkupnaCena() {
        return ukupnaCena;
    }

    public void setUkupnaCena(BigDecimal ukupnaCena) {
        this.ukupnaCena = ukupnaCena;
    }

    public StatusPrijave getStatus() {
        return status;
    }

    public void setStatus(StatusPrijave status) {
        this.status = status;
    }

    public KorisnikDTO getKorisnikDTO() {
        return korisnikDTO;
    }

    public void setKorisnikDTO(KorisnikDTO korisnikDTO) {
        this.korisnikDTO = korisnikDTO;
    }

    public List<StavkaPrijaveDTO> getStavkeDTO() {
        return stavkeDTO;
    }

    public void setStavkeDTO(List<StavkaPrijaveDTO> stavkeDTO) {
        this.stavkeDTO = stavkeDTO;
    }

    public Integer getKorisnikId() {
        return korisnikId;
    }

    public void setKorisnikId(Integer korisnikId) {
        this.korisnikId = korisnikId;
    }

    public List<Integer> getTerminIds() {
        return terminIds;
    }

    public void setTerminIds(List<Integer> terminIds) {
        this.terminIds = terminIds;
    }

}

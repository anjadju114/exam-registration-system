package com.fon.prijava_prijemnog.dto;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class StavkaPrijaveDTO {

    private Integer stavkaPrijaveId;
    private BigDecimal cena;
    private TerminDTO terminDTO;
    private Integer terminId;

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

    public TerminDTO getTerminDTO() {
        return terminDTO;
    }

    public void setTerminDTO(TerminDTO terminDTO) {
        this.terminDTO = terminDTO;
    }

    public Integer getTerminId() {
        return terminId;
    }

    public void setTerminId(Integer terminId) {
        this.terminId = terminId;
    }

}

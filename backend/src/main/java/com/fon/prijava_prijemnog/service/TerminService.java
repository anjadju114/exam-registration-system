package com.fon.prijava_prijemnog.service;

import com.fon.prijava_prijemnog.dto.TerminDTO;
import com.fon.prijava_prijemnog.enums.VrstaIspita;

import java.util.List;

public interface TerminService extends CrudService<TerminDTO, Integer> {

    List<TerminDTO> findByVrstaIspita(VrstaIspita vrstaIspita);

    List<TerminDTO> findRaspolozivi();
}

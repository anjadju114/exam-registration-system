package com.fon.prijava_prijemnog.service;

import com.fon.prijava_prijemnog.dto.KatalogDTO;
import com.fon.prijava_prijemnog.enums.VrstaIspita;
import java.math.BigDecimal;

public interface KatalogService extends CrudService<KatalogDTO, Integer> {

    KatalogDTO findVazeciKatalog();

    BigDecimal nadjiCenu(VrstaIspita vrstaIspita);
}

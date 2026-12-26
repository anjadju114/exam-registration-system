package com.fon.prijava_prijemnog.converter;

public interface Converter<E, D> {

    D toDTO(E entity);

    E toEntity(D dto);

}

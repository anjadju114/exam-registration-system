package com.fon.prijava_prijemnog.service;

import java.util.List;

public interface CrudService<T, ID> {

    T save(T dto);

    T update(ID id, T dto);

    void delete(ID id);

    T findById(ID id);

    List<T> findAll();
}

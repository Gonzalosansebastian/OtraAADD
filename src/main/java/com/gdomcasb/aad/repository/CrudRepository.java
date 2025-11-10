package com.gdomcasb.aad.repository;


import java.util.List;

public interface CrudRepository<T> {

    T insert(T entity);

    T read(T entity);

    List<T> findAll();

    T update(T entity);

    boolean delete(T entity);

}

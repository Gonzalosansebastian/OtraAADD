package com.gdomcasb.aad.repository;


import java.util.List;

public interface CrudRepository<T> {

    T insert(T entity);


    List<T> findAll();

    T findById(int id);

    T update(T entity);

    boolean delete(T entity);

}

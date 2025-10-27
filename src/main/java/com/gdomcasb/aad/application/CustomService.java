package com.gdomcasb.aad.application;

public interface CustomService<T> {
    boolean validate(T entity);
}

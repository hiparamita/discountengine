package com.example.step;

@FunctionalInterface

public interface Validator<T> {
    boolean validate(T obj);
    default Validator<T> and (Validator <T> other){
        return obj -> this.validate(obj)&& other.validate(obj);
    }
}

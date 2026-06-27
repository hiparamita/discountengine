package com.example.step;

@FunctionalInterface
public interface Transformer <T, R>{
R transform(T obj);
default <V>Transformer<T,V> andThen(Transformer<R,V> after){
   return t-> after.transform(this.transform(t)) ;
  }
}

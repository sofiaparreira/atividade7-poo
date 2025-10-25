package br.com.sis.interfaces;


public interface IService<T> {

    void add(T item);
    void remove();
    int getTotalItens();
}
package com.scheduler.repository;
import java.util.List;
public interface Repository<T> {
    void add(T entity);
    T get(int id);
    List<T> getAll();
    void update(T entity);
    void delete(int id);
}
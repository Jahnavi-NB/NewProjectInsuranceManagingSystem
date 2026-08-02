package com.crimsonlogic.repository;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public abstract class BaseRepository<ID,T> {

    protected final Map<ID,T> repository=new LinkedHashMap<>();

    protected abstract ID getId(T entity);

    //Create
    public boolean add(T entity){

        ID id=getId(entity);

        if(repository.containsKey(id)){
            return false;
        }

        repository.put(id,entity);
        return true;
    }

    //Read
    public Optional<T> get(ID id){
        return Optional.ofNullable(repository.get(id));
    }

    //Update
    public boolean update(T entity){

        ID id=getId(entity);

        if(!repository.containsKey(id)){
            return false;
        }

        repository.put(id,entity);
        return true;
    }

    //Delete
    public boolean delete(ID id){
        return repository.remove(id)!=null;
    }

    //View All
    public Collection<T> getAll(){
        return repository.values();
    }

    public boolean exists(ID id){
        return repository.containsKey(id);
    }

    public int count(){
        return repository.size();
    }
}
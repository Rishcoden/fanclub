package com.yunism.fanclub;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ModelService {

    private final ModelRepository repository;

    public ModelService(ModelRepository repository) {
        this.repository = repository;
    }


    public Model save(Model model) {
        return repository.save(model);
    }


    public List<Model> getAll() {
        return repository.findAll();
    }


    public Optional<Model> getById(int longtime) {
        return repository.findById(longtime);
    }


    public void deleteById(int longtime) {
        repository.deleteById(longtime);
    }
}

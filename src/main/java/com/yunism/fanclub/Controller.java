package com.yunism.fanclub;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@CrossOrigin(origins = {"*"})
@RestController
@RequestMapping("/yuvan")
public class Controller {

    private final ModelService service;

    public Controller(ModelService service) {
        this.service = service;
    }


    @PostMapping("/compose")
    public Model add(@RequestBody Model model) {
        return service.save(model);
    }


    @GetMapping("/hearthemagic")
    public List<Model> getAll() {
        return service.getAll();
    }


    @GetMapping("/{id}")
    public Optional<Model> getById(@PathVariable int id) {
        return service.getById(id);
    }


    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        service.deleteById(id);
        return "Deleted record with id: " + id;
    }
}

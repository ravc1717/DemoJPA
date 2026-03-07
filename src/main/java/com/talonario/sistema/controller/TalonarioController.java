package com.talonario.sistema.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.talonario.sistema.model.Talonario;
import com.talonario.sistema.service.TalonarioService;

@RestController
@RequestMapping("/talonario")
public class TalonarioController {

    @Autowired
    private TalonarioService service;

    @GetMapping
    public List<Talonario> listar() {
        return service.listar();
    }

    @PostMapping
    public Talonario guardar(@RequestBody Talonario t) {
        return service.guardar(t);
    }

    @GetMapping("/{id}")
    public Talonario buscar(@PathVariable int id) {
        return service.buscar(id);
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable int id) {
        return service.eliminar(id);
    }
}
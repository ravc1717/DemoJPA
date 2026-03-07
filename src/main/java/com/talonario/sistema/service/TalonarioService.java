package com.talonario.sistema.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.talonario.sistema.model.Talonario;

@Service
public class TalonarioService {

    // Lista en memoria donde se guardan los registros
    private List<Talonario> lista = new ArrayList<>();

    // LISTAR TODOS
    public List<Talonario> listar() {
        return lista;
    }

    // GUARDAR (CREATE)
    public Talonario guardar(Talonario t) {
        lista.add(t);
        return t;
    }

    // BUSCAR POR ID
    public Talonario buscar(int id) {
        for (Talonario tal : lista) {
            if (tal.getId() == id) {
                return tal;
            }
        }
        return null;
    }

    // ELIMINAR
    public String eliminar(int id) {
        lista.removeIf(t -> t.getId() == id);
        return "Registro eliminado correctamente";
    }
}
package com.talonario.sistema.service;

import java.util.List;
import com.talonario.sistema.model.Talonario;

public interface ITalonarioService {

    public List<Talonario> listarTalonarios();

    public Talonario guardarTalonario(Talonario talonario);

    public Talonario obtenerTalonarioPorId(Long id);

    public void eliminarTalonario(Long id);
}

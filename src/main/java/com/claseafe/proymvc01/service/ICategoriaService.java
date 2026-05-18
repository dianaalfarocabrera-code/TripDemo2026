package com.claseafe.proymvc01.service;

import java.util.List;

import com.claseafe.proymvc01.model.Categoria;

public interface ICategoriaService {

    List<Categoria> buscarTodos();

    Categoria buscarPorId(Integer idCategoria);

    void guardar(Categoria categoria);

}

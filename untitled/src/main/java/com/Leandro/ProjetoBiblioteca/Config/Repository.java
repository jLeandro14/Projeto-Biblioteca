package com.Leandro.ProjetoBiblioteca.Config;

import com.Leandro.ProjetoBiblioteca.Model.Livro;

import java.util.List;

public interface Repository<T> {

    void salvar(T objeto);

    List<T> listar();

    T buscarPorId(int id);

    boolean deletar(int id);

    T buscarTitulo(String titulo);

}
package com.todolist.todolistjfx.repository;

import java.util.List;

public interface Repository<T> {

    void salvar(T entidade);
    void remover(Long id);
    List<T> listarTodos();
    T buscarPorId(Long id);
}

package br.app.repositorio;

import java.util.List;
import java.util.Optional;

public interface RepositorioCrud<T, ID> {
    T salvar(T entidade);
    Optional<T> buscarPorId(ID id);
    List<T> listar();
    void remover(ID id);
}
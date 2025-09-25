package br.app.repositorio;

import br.app.model.Projeto;

import java.util.*;

public class RepositorioProjetoMemoria implements RepositorioCrud<Projeto, Long> {
    private final Map<Long, Projeto> dados = new LinkedHashMap<>();
    private long seq = 1;

    @Override public Projeto salvar(Projeto e) {
        Projeto s = e;
        if (e.getId() == null) s = new Projeto(seq++, e.getNome(), e.getDescricao(), e.getDataInicio(), e.getDataTerminoPrevista(), e.getStatus(), e.getGerente());
        dados.put(s.getId(), s);
        return s;
    }

    @Override public Optional<Projeto> buscarPorId(Long id) { return Optional.ofNullable(dados.get(id)); }
    @Override public List<Projeto> listar() { return new ArrayList<>(dados.values()); }
    @Override public void remover(Long id) { dados.remove(id); }
}
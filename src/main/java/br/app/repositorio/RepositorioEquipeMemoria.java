package br.app.repositorio;

import br.app.model.Equipe;

import java.util.*;

public class RepositorioEquipeMemoria implements RepositorioCrud<Equipe, Long> {
    private final Map<Long, Equipe> dados = new LinkedHashMap<>();
    private long seq = 1;

    @Override public Equipe salvar(Equipe e) {
        Equipe s = e;
        if (e.getId() == null) s = new Equipe(seq++, e.getNome(), e.getDescricao());
        dados.put(s.getId(), s);
        return s;
    }

    @Override public Optional<Equipe> buscarPorId(Long id) { return Optional.ofNullable(dados.get(id)); }
    @Override public List<Equipe> listar() { return new ArrayList<>(dados.values()); }
    @Override public void remover(Long id) { dados.remove(id); }
}
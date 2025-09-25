package br.app.controller;

import br.app.model.Equipe;
import br.app.model.Usuario;
import br.app.repositorio.RepositorioCrud;

import java.util.List;

public class EquipeControle {
    private final RepositorioCrud<Equipe, Long> repo;
    private final RepositorioCrud<Usuario, Long> usuarios;

    public EquipeControle(RepositorioCrud<Equipe, Long> repo, RepositorioCrud<Usuario, Long> usuarios) {
        this.repo = repo;
        this.usuarios = usuarios;
    }

    public Equipe criar(String nome, String descricao) {
        Equipe e = new Equipe(null, nome, descricao);
        return repo.salvar(e);
    }

    public void adicionarMembro(Long equipeId, Long usuarioId) {
        Equipe e = repo.buscarPorId(equipeId).orElseThrow();
        Usuario u = usuarios.buscarPorId(usuarioId).orElseThrow();
        e.getMembros().add(u);
        repo.salvar(e);
    }

    public List<Equipe> listar() { return repo.listar(); }
}
package br.app.controller;

import br.app.model.Perfil;
import br.app.model.Usuario;
import br.app.repositorio.RepositorioCrud;

import java.util.List;

public class UsuarioControle {
    private final RepositorioCrud<Usuario, Long> repo;

    public UsuarioControle(RepositorioCrud<Usuario, Long> repo) { this.repo = repo; }

    public Usuario criar(String nomeCompleto, String cpf, String email, String cargo, String login, String senha, Perfil perfil) {
        Usuario u = new Usuario(null, nomeCompleto, cpf, email, cargo, login, senha, perfil);
        return repo.salvar(u);
    }

    public List<Usuario> listar() { return repo.listar(); }
}
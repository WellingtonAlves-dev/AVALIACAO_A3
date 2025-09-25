package br.app.controller;

import br.app.model.*;
import br.app.repositorio.RepositorioCrud;

import java.time.LocalDate;
import java.util.List;

public class ProjetoControle {
    private final RepositorioCrud<Projeto, Long> repo;
    private final RepositorioCrud<Usuario, Long> usuarios;
    private final RepositorioCrud<Equipe, Long> equipes;

    public ProjetoControle(RepositorioCrud<Projeto, Long> repo, RepositorioCrud<Usuario, Long> usuarios, RepositorioCrud<Equipe, Long> equipes) {
        this.repo = repo;
        this.usuarios = usuarios;
        this.equipes = equipes;
    }

    public Projeto criar(String nome, String descricao, LocalDate inicio, LocalDate terminoPrevisto, Status status, Long gerenteId) {
        Usuario g = usuarios.buscarPorId(gerenteId).orElseThrow();
        Projeto p = new Projeto(null, nome, descricao, inicio, terminoPrevisto, status, g);
        return repo.salvar(p);
    }

    public void vincularEquipe(Long projetoId, Long equipeId) {
        Projeto p = repo.buscarPorId(projetoId).orElseThrow();
        Equipe e = equipes.buscarPorId(equipeId).orElseThrow();
        p.getEquipes().add(e);
        repo.salvar(p);
    }

    public void atualizarStatus(Long projetoId, Status status) {
        Projeto p = repo.buscarPorId(projetoId).orElseThrow();
        p.setStatus(status);
        repo.salvar(p);
    }

    public List<Projeto> listar() { return repo.listar(); }
}
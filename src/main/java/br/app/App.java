package br.app;

import br.app.controller.EquipeControle;
import br.app.controller.ProjetoControle;
import br.app.controller.UsuarioControle;
import br.app.model.*;
import br.app.repositorio.*;

import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        RepositorioCrud<Usuario, Long> usuarios = new RepositorioUsuarioMemoria();
        RepositorioCrud<Equipe, Long> equipes = new RepositorioEquipeMemoria();
        RepositorioCrud<Projeto, Long> projetos = new RepositorioProjetoMemoria();

        UsuarioControle usuarioControle = new UsuarioControle(usuarios);
        EquipeControle equipeControle = new EquipeControle(equipes, usuarios);
        ProjetoControle projetoControle = new ProjetoControle(projetos, usuarios, equipes);

        Usuario gerente = usuarioControle.criar("Wellington", "11111111111", "w@email.com", "Gerente", "w", "123", Perfil.GERENTE);
        Usuario colaborador = usuarioControle.criar("Colab", "22222222222", "c@email.com", "Colaborador", "c", "123", Perfil.COLABORADOR);

        Equipe equipe = equipeControle.criar("Equipe A", "Equipe principal");
        equipeControle.adicionarMembro(equipe.getId(), gerente.getId());
        equipeControle.adicionarMembro(equipe.getId(), colaborador.getId());

        Projeto projeto = projetoControle.criar("Sistema POO", "Gestão de usuários, projetos e equipes", LocalDate.now(), LocalDate.now().plusDays(30), Status.PLANEJADO, gerente.getId());
        projetoControle.vincularEquipe(projeto.getId(), equipe.getId());
        projetoControle.atualizarStatus(projeto.getId(), Status.EM_ANDAMENTO);

        usuarioControle.listar().forEach(u -> System.out.println("USUARIO:" + u.getId() + ":" + u.getLogin() + ":" + u.getPerfil()));
        equipeControle.listar().forEach(e -> System.out.println("EQUIPE:" + e.getId() + ":" + e.getNome() + ":" + e.getMembros().size()));
        projetoControle.listar().forEach(p -> System.out.println("PROJETO:" + p.getId() + ":" + p.getNome() + ":" + p.getStatus()));
    }
}
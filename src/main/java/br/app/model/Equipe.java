package br.app.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Equipe {
    private final Long id;
    private String nome;
    private String descricao;
    private final List<Usuario> membros = new ArrayList<>();

    public Equipe(Long id, String nome, String descricao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public List<Usuario> getMembros() { return membros; }
    @Override public boolean equals(Object o) { if (this == o) return true; if (!(o instanceof Equipe)) return false; Equipe equipe = (Equipe) o; return Objects.equals(id, equipe.id); }
    @Override public int hashCode() { return Objects.hash(id); }
}
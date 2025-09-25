package br.app.repositorio;

import br.app.model.Usuario;

import java.util.*;

public class RepositorioUsuarioMemoria implements RepositorioCrud<Usuario, Long> {
    private final Map<Long, Usuario> dados = new LinkedHashMap<>();
    private long seq = 1;

    @Override public Usuario salvar(Usuario e) {
        Usuario s = e;
        if (e.getId() == null) s = new Usuario(seq++, e.getNomeCompleto(), e.getCpf(), e.getEmail(), e.getCargo(), e.getLogin(), e.getSenha(), e.getPerfil());
        dados.put(s.getId(), s);
        return s;
    }

    @Override public Optional<Usuario> buscarPorId(Long id) { return Optional.ofNullable(dados.get(id)); }
    @Override public List<Usuario> listar() { return new ArrayList<>(dados.values()); }
    @Override public void remover(Long id) { dados.remove(id); }
}
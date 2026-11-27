package br.senai.prova.service;

import br.senai.prova.model.usuarios;
import br.senai.prova.repository.usuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class usuarioService {
    private final usuarioRepository repository;
    private final PasswordEncoder hash;

    public usuarioService(usuarioRepository repository, PasswordEncoder hash) {
        this.repository = repository;
        this.hash = hash;
    }

    public List<usuarios> listar() {
        return repository.findAll();
    }

    public usuarios buscarPorId(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado(a)"));
    }

    public usuarios salvar(usuarios item) {
        item.setSenha(hash.encode(item.getSenha()));

        return repository.save(item);
    }

    public usuarios cadastrar(usuarios item) { return salvar(item); }

    public usuarios editar(Long id, usuarios item) {
        usuarios existente = buscarPorId(id);

        if (item.getNome() != null) {
            existente.setNome(item.getNome());
        }

        if (item.getLogin() != null) {
            existente.setLogin(item.getLogin());
        }

        if (item.getSenha() != null) {
            existente.setSenha(hash.encode(item.getSenha()));
        }

        return repository.save(existente);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}

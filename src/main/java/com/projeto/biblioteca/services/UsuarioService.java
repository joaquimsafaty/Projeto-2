package com.projeto.biblioteca.services;


import com.projeto.biblioteca.entities.Usuario;
import com.projeto.biblioteca.exceptions.UsuarioInvalidoException;
import com.projeto.biblioteca.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario cadastrarUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public Usuario buscarUsuario(Long id) throws UsuarioInvalidoException {
        return usuarioRepository.findById(id).orElseThrow(() -> new UsuarioInvalidoException("Usuário não encontrado"));
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    public Usuario atualizarUsuario(Long id, Usuario usuario) throws UsuarioInvalidoException {
        if(!usuarioRepository.existsById(id)){
            throw new UsuarioInvalidoException("Usuario não encontrado");
        }

        Usuario usuarioAtualizado= usuarioRepository.findById(id).get();
        usuarioAtualizado.setNome(usuario.getNome());
        usuarioAtualizado.setEmail(usuario.getEmail());
        usuarioAtualizado.setTelefone(usuario.getTelefone());

        return usuarioRepository.save(usuarioAtualizado);
    }

    public void deletarUsuario(Long id) throws UsuarioInvalidoException {
        if(!usuarioRepository.existsById(id)){
            throw new UsuarioInvalidoException("Usuario não encontrado");
        }
        usuarioRepository.deleteById(id);
    }


}

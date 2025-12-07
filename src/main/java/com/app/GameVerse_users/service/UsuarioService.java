package com.app.GameVerse_users.service;
import com.app.GameVerse_users.model.Usuario;
import com.app.GameVerse_users.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    public Usuario registrarUsuario(Usuario usuario) throws Exception {
        if (repository.findByCorreo(usuario.getCorreo()).isPresent()) {
            throw new Exception("El correo ya está registrado");
        }
        return repository.save(usuario);
    }

    public Usuario login(String correo, String password) {
        return repository.findByCorreoAndPassword(correo, password).orElse(null);
    }

    public List<Usuario> obtenerTodos() {
        return repository.findAll();
    }
}

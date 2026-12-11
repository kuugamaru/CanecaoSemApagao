package Controller;

import dao.UsuarioDAO;
import models.Usuario;
import service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    private final UsuarioDAO usuarioDAO;

    public AuthController() throws SQLException {
        this.usuarioDAO = new UsuarioDAO();

    }

    @CrossOrigin(origins = "*")

    @PostMapping("/registrar")
    public ResponseEntity<?> registrar(@RequestBody Map<String, String> corpo) throws SQLException {
        String nome = corpo.get("nome");
        String email = corpo.get("email");
        String senha = corpo.get("senha");

        if (nome == null || email == null || senha == null || nome.isBlank() || email.isBlank() || senha.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("erro", "Preencha todos os campos"));
        }

        Usuario usuario = new Usuario();
        usuario.setNome(nome);
        usuario.setEmail(email);
        if (usuarioDAO.buscarPorEmail(email) != null) {
            return ResponseEntity.status(409).body(Map.of("erro", "Este email já está cadastrado"));
        }
        usuario.setSenhaHash(AuthService.hashSenha(senha));

        int id = usuarioDAO.cadastrar(usuario);
        return ResponseEntity.status(201).body(usuarioPublico(id, nome, email));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> corpo) throws SQLException {
        String email = corpo.get("email");
        String senha = corpo.get("senha");

        if (email == null || senha == null || email.isBlank() || senha.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("erro", "Preencha email e senha"));
        }

        Usuario usuario = usuarioDAO.buscarPorEmail(email);
        if (usuario == null || usuario.getSenhaHash() == null
                || !AuthService.verificarSenha(senha, usuario.getSenhaHash())) {
            return ResponseEntity.status(401).body(Map.of("erro", "Email ou senha incorretos"));
        }

        return ResponseEntity.ok(usuarioPublico(usuario.getId(), usuario.getNome(), usuario.getEmail()));
    }   

    

    private Map<String, Object> usuarioPublico(int id, String nome, String email) {
        return Map.of("id", id, "nome", nome, "email", email);
    }
}
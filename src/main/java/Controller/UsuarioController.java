package Controller;

import java.sql.SQLException;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dao.UsuarioDAO;
import models.Usuario;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioDAO usuarioDAO;

    public UsuarioController() throws SQLException {
        this.usuarioDAO = new UsuarioDAO();
    }

    @GetMapping
    public List<Usuario> listar() throws SQLException {
        return usuarioDAO.consultar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscar(@PathVariable int id) throws SQLException {
        Usuario u = usuarioDAO.consultarPorId(id);
        return u != null ? ResponseEntity.ok(u) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Integer> cadastrar(@RequestBody Usuario u) throws SQLException {
        int id = usuarioDAO.cadastrar(u);
        return ResponseEntity.status(201).body(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Boolean> atualizar(@PathVariable int id, @RequestBody Usuario u) throws SQLException {
        u.setId(id);
        return ResponseEntity.ok(usuarioDAO.atualizar(u));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> remover(@PathVariable int id) throws SQLException {
        return ResponseEntity.ok(usuarioDAO.remover(id));
    }
}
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

import dao.GestorDAO;
import models.Gestor;

@RestController
@RequestMapping("/api/gestores")
public class GestorController {

    private final GestorDAO gestorDAO;

    public GestorController() throws SQLException {
        this.gestorDAO = new GestorDAO();
    }

    @GetMapping
    public List<Gestor> listar() throws SQLException {
        return gestorDAO.consultar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Gestor> buscar(@PathVariable int id) throws SQLException {
        Gestor g = gestorDAO.consultarPorId(id);
        return g != null ? ResponseEntity.ok(g) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Integer> cadastrar(@RequestBody Gestor g) throws SQLException {
        int id = gestorDAO.cadastrar(g);
        return ResponseEntity.status(201).body(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Boolean> atualizar(@PathVariable int id, @RequestBody Gestor g) throws SQLException {
        g.setId(id);
        return ResponseEntity.ok(gestorDAO.atualizar(g));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> remover(@PathVariable int id) throws SQLException {
        return ResponseEntity.ok(gestorDAO.remover(id));
    }
}
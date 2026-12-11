package Controller;

import java.sql.SQLException;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dao.OcorrenciaDAO;
import models.Ocorrencia;

@RestController
@RequestMapping("/api/ocorrencias")
public class OcorrenciaController {

    private final OcorrenciaDAO ocorrenciaDAO;

    public OcorrenciaController() {
        this.ocorrenciaDAO = new OcorrenciaDAO();
    }

    @CrossOrigin(origins = "*")

    @GetMapping
    public List<Ocorrencia> listar() throws SQLException {
        return ocorrenciaDAO.consultar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ocorrencia> buscar(@PathVariable int id) throws SQLException {
        Ocorrencia o = ocorrenciaDAO.consultarPorId(id);
        return o != null ? ResponseEntity.ok(o) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Integer> cadastrar(@RequestBody Ocorrencia o) throws SQLException {
        int id = ocorrenciaDAO.cadastrar(o);
        return ResponseEntity.status(201).body(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Boolean> atualizar(@PathVariable int id, @RequestBody Ocorrencia o) throws SQLException {
        o.setId(id);
        return ResponseEntity.ok(ocorrenciaDAO.atualizar(o));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> remover(@PathVariable int id) throws SQLException {
        return ResponseEntity.ok(ocorrenciaDAO.remover(id));
    }

    
}
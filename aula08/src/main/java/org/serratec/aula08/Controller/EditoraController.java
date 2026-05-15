package org.serratec.aula08.Controller;

import jakarta.validation.Valid;
import org.serratec.aula08.Domain.Editora;
import org.serratec.aula08.Repository.EditoraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/editoras")
public class EditoraController {

    @Autowired
    private EditoraRepository editoraRepository;

    public EditoraController(EditoraRepository editoraRepository) {
        this.editoraRepository = editoraRepository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Editora> cadastrarEditora(@Valid @RequestBody Editora editora){
        editoraRepository.save(editora);
        return ResponseEntity.status(HttpStatus.CREATED).body(editora);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Editora> buscarEditoras(){
        List<Editora> editoras = editoraRepository.findAll();
        return editoraRepository.findAll();
    }

    @GetMapping("/{id}")
    public Editora buscarEditoraPorId(@PathVariable @Valid Long id){
        return editoraRepository.findById(id).map(editora -> editoraRepository.save(editora)).orElse(null);
    }
}

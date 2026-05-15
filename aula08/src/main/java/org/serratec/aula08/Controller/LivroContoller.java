package org.serratec.aula08.Controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NegativeOrZero;
import org.serratec.aula08.Domain.Livro;
import org.serratec.aula08.Repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroContoller {

    @Autowired
    private LivroRepository livroRepository;

    public LivroContoller(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Livro> inserirLivro(@Valid @RequestBody Livro livro){
        Livro livroSalvo = livroRepository.save(livro);
        return ResponseEntity.status(HttpStatus.CREATED).body(livroSalvo);
    }

    @GetMapping
    public List<Livro> buscarLivros(){
        return livroRepository.findAll();
    }



}

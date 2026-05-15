package org.serratec.aula08.Controller;

import jakarta.validation.Valid;
import org.serratec.aula08.Domain.Avaliacao;
import org.serratec.aula08.Repository.AvaliacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/avaliacoes")
public class AvaliacaoController {

    @Autowired
    private AvaliacaoRepository avaliacoeRepository;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Avaliacao criarAvaliacao(@Valid @RequestBody Avaliacao avaliacao){
        return avaliacoeRepository.save(avaliacao);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<List<Avaliacao>> buscarAvaliacoes(){
        List<Avaliacao> avaliacoes = avaliacoeRepository.findAll();
        return ResponseEntity.ok(avaliacoes);
    }

}

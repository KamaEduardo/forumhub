package com.forumhub.forumhub.controller;

import com.forumhub.forumhub.model.Topico;
import com.forumhub.forumhub.dto.DadosCadastroTopico;
import com.forumhub.forumhub.repository.TopicoRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoRepository repository;

    public TopicoController(TopicoRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Topico criar(@RequestBody @Valid DadosCadastroTopico dados){

        if(repository.findByTituloAndMensagem(dados.titulo(), dados.mensagem()).isPresent()){
            throw new RuntimeException("Topico duplicado");
        }

        Topico topico = new Topico();

        topico.setTitulo(dados.titulo());
        topico.setMensagem(dados.mensagem());
        topico.setCurso(dados.curso());
        topico.setStatus("ABERTO");
        topico.setDataCriacao(LocalDateTime.now());

        return repository.save(topico);
    }

    @GetMapping("/listar")
    public List<Topico> listar(){
        return repository.findAll();
    }

    @GetMapping("/detalhar/{id}")
    public Topico detalhar(@PathVariable Long id){
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Topico não encontrado"));
    }

    @PutMapping("/{id}")
    public Topico atualizar(@PathVariable Long id, @RequestBody DadosCadastroTopico dados){

        Topico topico = repository.findById(id)
                .orElseThrow();

        topico.setTitulo(dados.titulo());
        topico.setMensagem(dados.mensagem());
        

        return repository.save(topico);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        repository.deleteById(id);
    }
}
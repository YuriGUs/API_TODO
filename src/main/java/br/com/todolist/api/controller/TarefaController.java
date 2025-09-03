package br.com.todolist.api.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.todolist.api.dto.TarefaRequestDTO;
import br.com.todolist.api.dto.TarefaResponseDTO;
import br.com.todolist.api.service.TarefaService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {
  
  private final TarefaService tarefaService;

  public TarefaController(TarefaService tarefaService) {
    this.tarefaService = tarefaService;
  }

  @PostMapping
  public ResponseEntity<TarefaResponseDTO> criarTarefa(@Valid @RequestBody TarefaRequestDTO tarefaRequestDTO) {
    TarefaResponseDTO novaTarefa = tarefaService.criarTarefa(tarefaRequestDTO);
    return new ResponseEntity<>(novaTarefa, HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<TarefaResponseDTO>> listarTodasTarefas() {
    List<TarefaResponseDTO> tarefas = tarefaService.listarTodasTarefas();
    return ResponseEntity.ok(tarefas);
  }

  @PutMapping("/{id}")
  public ResponseEntity<TarefaResponseDTO> atualizarTarefa(@PathVariable Long id, @Valid @RequestBody TarefaRequestDTO tarefaRequestDTO) {
    try {
      TarefaResponseDTO tarefaAtualizada = tarefaService.atualizarTarefa(id, tarefaRequestDTO);
      return ResponseEntity.ok(tarefaAtualizada);
    } catch (RuntimeException e) {
      return ResponseEntity.notFound().build();
    }
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deletarTarefa(@PathVariable Long id) {
    tarefaService.deletarTarefa(id);
    return ResponseEntity.noContent().build();
  }
}

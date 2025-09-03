package br.com.todolist.api.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import br.com.todolist.api.dto.TarefaRequestDTO;
import br.com.todolist.api.dto.TarefaResponseDTO;
import br.com.todolist.api.model.Tarefa;
import br.com.todolist.api.repository.TarefaRepository;

@Service
public class TarefaService {

  private final TarefaRepository tarefaRepository;

  public TarefaService(TarefaRepository tarefaRepository) {
    this.tarefaRepository = tarefaRepository;
  }

  public TarefaResponseDTO criarTarefa(TarefaRequestDTO tarefaRequestDTO) {
    Tarefa tarefa = new Tarefa();
    tarefa.setDescricao(tarefaRequestDTO.getDescricao());
    tarefa.setConcluida(false);
  
    Tarefa tarefaSalva = tarefaRepository.save(tarefa);
    return toResponseDTO(tarefaSalva);
  }

  public List<TarefaResponseDTO> listarTodasTarefas() {
    return tarefaRepository.findAll()
        .stream()
        .map(this::toResponseDTO)
        .collect(Collectors.toList());
  }

  public Optional<Tarefa> buscarTarefaPorId(Long id) {
    return tarefaRepository.findById(id);
  }

  public TarefaResponseDTO atualizarTarefa(Long id, TarefaRequestDTO tarefaRequestDTO) {
    Tarefa tarefa = tarefaRepository.findById(id).orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));

    tarefa.setDescricao(tarefaRequestDTO.getDescricao());
    Tarefa tarefaAtualizada = tarefaRepository.save(tarefa);
    return toResponseDTO(tarefaAtualizada);
  }

  public void deletarTarefa(Long id) {
    tarefaRepository.deleteById(id);
  }

  private TarefaResponseDTO toResponseDTO(Tarefa tarefa) {
    TarefaResponseDTO dto = new TarefaResponseDTO();
    dto.setId(tarefa.getId());
    dto.setDescricao(tarefa.getDescricao());
    dto.setConcluida(tarefa.isConcluida());
    return dto;
  }
}


package br.com.todolist.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.todolist.api.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
  
}

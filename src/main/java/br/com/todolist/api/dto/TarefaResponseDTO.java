package br.com.todolist.api.dto;

import lombok.Getter;
import lombok.Setter;

// Será o que a API vai enviar/responder de volta

@Getter
@Setter
public class TarefaResponseDTO {
  
  private Long id;
  private String descricao;
  private boolean concluida; 
}

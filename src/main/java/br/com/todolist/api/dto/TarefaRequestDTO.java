package br.com.todolist.api.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

// O que a API espera receber

@Getter
@Setter
public class TarefaRequestDTO {
  
  @NotBlank(message = "A descrição não pode estar em branco.")
  private String descricao;
}

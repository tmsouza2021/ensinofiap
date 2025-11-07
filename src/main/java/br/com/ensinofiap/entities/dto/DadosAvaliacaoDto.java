package br.com.ensinofiap.entities.dto;

import java.util.UUID;

public record DadosAvaliacaoDto(String descricao, UUID idCurso, UUID idAluno, Boolean isUrgente, Integer nota) {

}
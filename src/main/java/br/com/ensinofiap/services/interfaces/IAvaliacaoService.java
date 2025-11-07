package br.com.ensinofiap.services.interfaces;

import java.util.List;
import java.util.UUID;

import br.com.ensinofiap.entities.dto.AvaliacaoDto;
import br.com.ensinofiap.entities.dto.DadosAvaliacaoDto;

public interface IAvaliacaoService {
	AvaliacaoDto buscarPorId(UUID id);
	List<AvaliacaoDto> buscarTodos();
	void criar(DadosAvaliacaoDto dados);
}
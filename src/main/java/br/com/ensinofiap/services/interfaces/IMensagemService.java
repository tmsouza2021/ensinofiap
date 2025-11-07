package br.com.ensinofiap.services.interfaces;

import java.util.UUID;

import br.com.ensinofiap.entities.dto.DadosAvaliacaoDto;

public interface IMensagemService {
	void salvar(DadosAvaliacaoDto dados, UUID idAvaliacao);
}
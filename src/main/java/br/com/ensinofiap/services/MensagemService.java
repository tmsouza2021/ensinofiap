package br.com.ensinofiap.services;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.azure.messaging.servicebus.ServiceBusClientBuilder;
import com.azure.messaging.servicebus.ServiceBusMessage;
import com.azure.messaging.servicebus.ServiceBusSenderClient;

import br.com.ensinofiap.entities.dto.CursoDto;
import br.com.ensinofiap.entities.dto.DadosAvaliacaoDto;
import br.com.ensinofiap.entities.dto.UsuarioDtoResponse;
import br.com.ensinofiap.services.interfaces.ICursoService;
import br.com.ensinofiap.services.interfaces.IMensagemService;
import br.com.ensinofiap.services.interfaces.IUsuarioService;

@Service
public class MensagemService implements IMensagemService{
	
	private ICursoService cursoService;

	private IUsuarioService usuarioService;
	
	private ServiceBusSenderClient serviceBusSenderClient;
	
    public static final String CONEXAO = "Endpoint=sb://ensino.servicebus.windows.net/;SharedAccessKeyName=RootManageSharedAccessKey;SharedAccessKey=6zkucEfA77L65NlTWaEB8EVwNuBHZESBU+ASbLyLemo=";
    public static final String FILA = "avaliacoes-urgentes";
	
	public MensagemService(ICursoService cursoService, IUsuarioService usuarioService) {
		this.cursoService = cursoService;
		this.usuarioService = usuarioService;
		
		serviceBusSenderClient = new ServiceBusClientBuilder().connectionString(CONEXAO)
														      .sender()
															  .queueName(FILA)
															  .buildClient();
	}
	
	@Override
	public void salvar(DadosAvaliacaoDto dados, UUID idAvaliacao) {
		salvarMensagem(montarMensagem(dados, idAvaliacao, buscarCurso(dados.idCurso()), buscarAluno(dados.idAluno())));
	}

	private void salvarMensagem(String mensagem) {
		serviceBusSenderClient.sendMessage(new ServiceBusMessage(mensagem));
	}

	private String montarMensagem(DadosAvaliacaoDto dados, UUID idAvaliacao, CursoDto curso, UsuarioDtoResponse aluno) {
		String mensagem = "Olá administradores." + System.lineSeparator() + System.lineSeparator() +
						  "Foi realizada uma avaliação urgente. Seguem os dados da avaliação" + System.lineSeparator() + System.lineSeparator() +
						  "Dados do curso: " + System.lineSeparator() + System.lineSeparator() +
						  "Nome: " + curso.nome() + "." + System.lineSeparator() + System.lineSeparator() +
						  "Dados do aluno: " + System.lineSeparator() + System.lineSeparator() +
						  "Nome: " + aluno.nome() + "." + System.lineSeparator() +
						  "ID: " + aluno.id() + "." + System.lineSeparator() + System.lineSeparator() +
						  "Dados do avaliação: " + System.lineSeparator() + System.lineSeparator() +
						  "ID: " + idAvaliacao + "." + System.lineSeparator() +
						  "Descrição: " + dados.descricao() + "." + System.lineSeparator() +
						  "Nota: " + dados.nota() + ".";
							
		return mensagem;
	}

	private CursoDto buscarCurso(UUID idCurso) {
		return cursoService.buscarPorId(idCurso);		
	}

	private UsuarioDtoResponse buscarAluno(UUID idAluno) {
		return usuarioService.buscarPorId(idAluno);
	}
}
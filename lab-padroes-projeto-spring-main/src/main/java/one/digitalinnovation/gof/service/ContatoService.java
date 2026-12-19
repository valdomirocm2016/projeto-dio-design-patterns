package one.digitalinnovation.gof.service;
import java.util.List;
import java.util.Optional;

import one.digitalinnovation.gof.model.Contato;
import one.digitalinnovation.gof.model.ContatoDTO;

public interface ContatoService {
	
	List<ContatoDTO> buscarTodos(Long clientId);

	Optional<ContatoDTO> buscarPorId(Long idContato, Long idCliente);

	ContatoDTO inserir(Contato contato, Long ClientId);

	void atualizar(Long id, ContatoDTO contato);

	void inativar(Long id);

}

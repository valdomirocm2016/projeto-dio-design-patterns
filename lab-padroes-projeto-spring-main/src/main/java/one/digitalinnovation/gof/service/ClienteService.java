package one.digitalinnovation.gof.service;

import java.util.List;

import one.digitalinnovation.gof.model.Cliente;
import one.digitalinnovation.gof.model.ClienteDTO;

/**
 * Interface que define o padrão <b>Strategy</b> no domínio de cliente. Com
 * isso, se necessário, podemos ter multiplas implementações dessa mesma
 * interface.
 * 
 * @author falvojr
 */
public interface ClienteService {

	List<ClienteDTO> buscarTodos();

	ClienteDTO buscarPorId(Long id);

	ClienteDTO inserir(Cliente cliente);

	ClienteDTO atualizar(Long id, Cliente cliente);

	void deletar(Long id);

}

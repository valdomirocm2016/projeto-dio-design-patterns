package one.digitalinnovation.gof.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import one.digitalinnovation.gof.model.Cliente;
import one.digitalinnovation.gof.model.ClienteDTO;
import one.digitalinnovation.gof.model.ClienteRepository;
import one.digitalinnovation.gof.model.ContatoRepository;
import one.digitalinnovation.gof.model.Endereco;
import one.digitalinnovation.gof.model.EnderecoRepository;
import one.digitalinnovation.gof.service.ClienteService;
import one.digitalinnovation.gof.service.ViaCepService;

/**
 * Implementação da <b>Strategy</b> {@link ClienteService}, a qual pode ser
 * injetada pelo Spring (via {@link Autowired}). Com isso, como essa classe é um
 * {@link Service}, ela será tratada como um <b>Singleton</b>.
 * 
 * @author falvojr
 */
@Service
public class ClienteServiceImpl implements ClienteService {

	// Singleton: Injetar os componentes do Spring com @Autowired.
	@Autowired
	private ClienteRepository clienteRepository;
	@Autowired
	private EnderecoRepository enderecoRepository;
	@Autowired
	private ViaCepService viaCepService;
	@Autowired ContatoRepository contatoRepository;
	
	// Strategy: Implementar os métodos definidos na interface.
	// Facade: Abstrair integrações com subsistemas, provendo uma interface simples.

	@Override
	@Transactional(readOnly = true)
	public List<ClienteDTO> buscarTodos() {
		// Buscar todos os Clientes.
		List<Cliente> clientes = clienteRepository.findAll();
		
		return clientes.stream().map(e -> new ClienteDTO(e)).collect(Collectors.toList());
	}

	@Override
	@Transactional(readOnly = true)
	public ClienteDTO buscarPorId(Long id) {
		// Buscar Cliente por ID.
		Cliente cliente = clienteRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado"));
		
		
		return new ClienteDTO(cliente);
	}

	@Override
	@Transactional
	public ClienteDTO inserir(Cliente cliente) {
		return salvarClienteComCep(cliente);
	}

	/*atualizar não vai atualizar a lista de contatos visto que o metodo só vai atualizar informações 
	 * do cliente e endereço, existe um endpoint para atualizar os contatos de cada cliente*/
	@Override
	@Transactional
	public ClienteDTO atualizar(Long id, Cliente cliente) {
		// Buscar Cliente por ID, caso exista:
		
		Cliente clienteBd = clienteRepository.findById(id)
				.orElseThrow( () -> new EntityNotFoundException("Dados não encontrado"));
		
		clienteBd.setNome(cliente.getNome());
		
		if(cliente.getEndereco() != null && cliente.getEndereco().getCep() !=null) {
			
			String cep= cliente.getEndereco().getCep();
			Endereco endereco = enderecoRepository.findById(cep)
					.orElseGet( () -> {
						Endereco novoEnd= viaCepService.consultarCep(cep);
						return enderecoRepository.save(novoEnd);
					});
			
			clienteBd.setEndereco(endereco);
			
		}
		
		Cliente clienteAtualizado=clienteRepository.save(clienteBd);
		
		return new ClienteDTO(clienteAtualizado);

	}

	@Override
	public void deletar(Long id) {
		// Deletar Cliente por ID.
		clienteRepository.deleteById(id);
	}

	private ClienteDTO salvarClienteComCep(Cliente cliente) {
		// Verificar se o Endereco do Cliente já existe (pelo CEP).
		String cep = cliente.getEndereco().getCep();
		Endereco endereco = enderecoRepository.findById(cep).orElseGet(() -> {
			// Caso não exista, integrar com o ViaCEP e persistir o retorno.
			Endereco novoEndereco = viaCepService.consultarCep(cep);
			enderecoRepository.save(novoEndereco);
			return novoEndereco;
		});
		cliente.setEndereco(endereco);
		
		/*Associar os contatos ao cliente*/
		
		if (cliente.getContatos() != null) {
		    cliente.getContatos().forEach(cliente::adicionarContato);
		}
		
		// Inserir Cliente, vinculando o Endereco (novo ou existente).
		clienteRepository.save(cliente);
		
		return new ClienteDTO(cliente);
	}

}

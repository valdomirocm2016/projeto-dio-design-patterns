package one.digitalinnovation.gof.service.impl;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import one.digitalinnovation.gof.model.Cliente;
import one.digitalinnovation.gof.model.ClienteRepository;
import one.digitalinnovation.gof.model.Contato;
import one.digitalinnovation.gof.model.ContatoDTO;
import one.digitalinnovation.gof.model.ContatoRepository;
import one.digitalinnovation.gof.model.StatusContato;
import one.digitalinnovation.gof.service.ContatoService;

@Service
public class ContatoServiceImp implements ContatoService{
	
	@Autowired
	private ClienteRepository clienteRepository;
	@Autowired
	private ContatoRepository contatoRepository;

	@Override
	@Transactional(readOnly = true)
	public List<ContatoDTO> buscarTodos(Long clientId) {
		
		Cliente cliente = clienteRepository.findById(clientId)
				.orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado"));
		
		return   cliente.getContatos()
				.stream()
				.map(contato -> new ContatoDTO(contato))
				.collect(Collectors.toList());
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<ContatoDTO> buscarPorId(Long idContato, Long idCliente) {

		Cliente cliente = clienteRepository.findById(idCliente)
				.orElseThrow( () -> new EntityNotFoundException("Cliente não encontrado"));	
	
		
		return cliente.getContatos()
				.stream()
				.filter(contato -> contato.getId().equals(idContato))
				.findFirst().map( ct -> new ContatoDTO(ct));
	}

	@Override
	@Transactional
	public ContatoDTO inserir(Contato contato, Long IdCliente) {
		
		Cliente cliente = clienteRepository.findById(IdCliente)
				.orElseThrow( () -> new EntityNotFoundException("Cliente não encontrado"));
		
		cliente.adicionarContato(contato);
		
		Contato ct=contatoRepository.save(contato);
		
		return new ContatoDTO(ct);
		
	}

	@Override
	@Transactional
	public void atualizar( Long IdContato, ContatoDTO contato) {
		
		Contato contact = contatoRepository.findById(IdContato).
				orElseThrow( () -> new EntityNotFoundException("Contato não encontrado"));
		
	
			contact.setEmail(contato.getEmail());
			contact.setNomeContato(contato.getNomeContato());
			contact.setTelefonePrincipal(contato.getTelefonePrincipal());
			contact.setTipoContato(contato.getTipoContato());
			contact.setStatusContato(contato.getStatusContato());
		
	
		
		
	}

	@Override
	@Transactional
	public void inativar(Long id) {
		
	Contato contato =	contatoRepository.findById(id)
			.orElseThrow(() -> 
			new EntityNotFoundException("Contato não encontrado"));
	
	
		  contato.setStatusContato(StatusContato.INATIVO);
		
		
	}
	
	

}

package one.digitalinnovation.gof.model;

import java.util.List;
import java.util.stream.Collectors;

public class ClienteDTO {
	
	    private Long id;
	    private String nome;
	    private Endereco endereco;
	    private List<ContatoDTO> contatos;

	public ClienteDTO(Cliente entity) {
		this.id=entity.getId();
		this.nome=entity.getNome();
		this.endereco = entity.getEndereco();

	    this.contatos = entity.getContatos()
	            .stream()
	            .map(contato-> new ContatoDTO(contato))
	            .collect(Collectors.toList());
		
	}

	public ClienteDTO(Long id, String nome, Endereco endereco, List<ContatoDTO> contatos) {
		super();
		this.id = id;
		this.nome = nome;
		this.endereco = endereco;
		this.contatos = contatos;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Endereco getEndereco() {
		return endereco;
	}

	public void setEndereco(Endereco endereco) {
		this.endereco = endereco;
	}

	public List<ContatoDTO> getContatos() {
		return contatos;
	}

	public void setContatos(List<ContatoDTO> contatos) {
		this.contatos = contatos;
	}
	

}

package one.digitalinnovation.gof.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Cliente implements Serializable{

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	private String nome;
	@ManyToOne
	private Endereco endereco;
	
	@OneToMany(
		    mappedBy = "cliente",
		    cascade = CascadeType.ALL,
		    orphanRemoval = true
		)
	
		private List<Contato> contatos = new ArrayList<>();
	
	public Cliente() {}

	public Cliente(Long id, String nome, Endereco endereco, List<Contato> contatos) {
		super();
		this.id = id;
		this.nome = nome;
		this.endereco = endereco;
		setContatos(contatos);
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
	
	public List<Contato> getContatos(){
		
		return contatos;
		
	}
	
	
	public void adicionarContato(Contato contato) {
		if (contato == null) {
	        throw new IllegalArgumentException("Contato não pode ser nulo");
	    }

	    if (!contatos.contains(contato)) {
	        contatos.add(contato);
	    }

	    contato.setCliente(this);
		
		
	}
	public void removerContato(Contato contato) {
	    
	    if (contato != null && contatos.remove(contato)) {
	        contato.setCliente(null);
	    }

	}
	public void setContatos(List<Contato> contatos) {
		
		if(contatos != null) {
			contatos.forEach( this::adicionarContato);
		}
		
	}

}

package one.digitalinnovation.gof.model;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Contato implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy= GenerationType.AUTO) /*ID auto incrementado*/
	private Long id;
	private String nomeContato;
	
	@Enumerated(EnumType.STRING)
	private TipoContato tipoContato;  /* PRINCIPAL - SECUNDARIO*/
	
	@Enumerated(EnumType.STRING)
	private StatusContato statusContato; /*ATIVO - INATIVO*/
	
	private String telefonePrincipal;
	private String email;
	
	
	@ManyToOne
	@JoinColumn(name = "cliente_id")
	@JsonIgnore
	private Cliente cliente;
	
	public Contato() {}
	
	public Contato(Long id, String nomeContato, TipoContato tipoContato, StatusContato statusContato,
			String telefonePrincipal, String email, Cliente cliente) {
		super();
		this.id = id;
		this.nomeContato = nomeContato;
		this.tipoContato = tipoContato;
		this.statusContato = statusContato;
		this.telefonePrincipal = telefonePrincipal;
		this.email = email;
		this.cliente = cliente;
	}
	public Cliente getCliente() {
		return cliente;
	}
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	
	public String getNomeContato() {
		return nomeContato;
	}
	public void setNomeContato(String nomeContato) {
		this.nomeContato = nomeContato;
	}
	public TipoContato getTipoContato() {
		return tipoContato;
	}
	public void setTipoContato(TipoContato tipoContato) {
		this.tipoContato = tipoContato;
	}
	public StatusContato getStatusContato() {
		return statusContato;
	}
	public void setStatusContato(StatusContato statusContato) {
		this.statusContato = statusContato;
	}
	public String getTelefonePrincipal() {
		return telefonePrincipal;
	}
	public void setTelefonePrincipal(String telefonePrincipal) {
		this.telefonePrincipal = telefonePrincipal;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	
	

}

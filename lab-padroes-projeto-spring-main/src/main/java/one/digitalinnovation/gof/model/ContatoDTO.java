package one.digitalinnovation.gof.model;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;

public class ContatoDTO {
	


	private Long id;
    private String nomeContato;
	private TipoContato tipoContato;  /* PRINCIPAL - SECUNDARIO*/
	private StatusContato statusContato; /*ATIVO - INATIVO*/
	private String telefonePrincipal;
	private String email;

	public ContatoDTO(Contato entity) {
		this.id=entity.getId();
		this.email= entity.getEmail();
		this.nomeContato=entity.getNomeContato();
		this.statusContato=entity.getStatusContato();
		this.tipoContato=entity.getTipoContato();
		this.telefonePrincipal = entity.getTelefonePrincipal();
		
	}

    

	public ContatoDTO(Long id, String nomeContato, TipoContato tipoContato, StatusContato statusContato,
			String telefonePrincipal, String email) {
		super();
		this.id = id;
		this.nomeContato = nomeContato;
		this.tipoContato = tipoContato;
		this.statusContato = statusContato;
		this.telefonePrincipal = telefonePrincipal;
		this.email = email;
	}

	public Long getId() {
		return id;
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
	
	

}

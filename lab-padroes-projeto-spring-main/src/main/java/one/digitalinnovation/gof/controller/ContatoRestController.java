package one.digitalinnovation.gof.controller;

import java.net.URI;
import java.net.http.HttpClient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import one.digitalinnovation.gof.model.Contato;
import one.digitalinnovation.gof.model.ContatoDTO;
import one.digitalinnovation.gof.service.ContatoService;

@RestController
@RequestMapping("/contatos")
public class ContatoRestController {

 @Autowired
 private ContatoService contatoService;
 
 @GetMapping("/{id}")
  public ResponseEntity<Iterable<ContatoDTO>> searchAllContactClient(@PathVariable Long id ){
	  
	  return ResponseEntity.ok(contatoService.buscarTodos(id));
	  
  }
 
 @GetMapping("cliente/{idCliente}/contact/{idContato}")
 public ResponseEntity<ContatoDTO> searchAllContactIdClient(@PathVariable Long idContato,@PathVariable Long idCliente){
	  
	  return contatoService.buscarPorId(idContato, idCliente)
			  .map( contato -> ResponseEntity.ok(contato))
			  .orElseGet(()-> ResponseEntity.notFound().build());
			  
			  
	  
 }
 
 @PutMapping("/{id}")
 public ResponseEntity<Void> disableContact(@PathVariable Long id){
	 
	 contatoService.inativar(id);
	return ResponseEntity.ok().build();
	 
 }
 
 @PutMapping("/{id}/change")
 public  ResponseEntity<ContatoDTO> changeContact(@PathVariable Long id, @RequestBody ContatoDTO contact){
	 
	 contatoService.atualizar(id, contact);
	 
	 return ResponseEntity.ok().body(contact);
	 
 }
 @PostMapping("/{id}")
 public ResponseEntity<ContatoDTO> createContact(@RequestBody Contato contato, @PathVariable Long id){
	 
	 ContatoDTO contact =contatoService.inserir(contato, id);
	 
	 URI uri= ServletUriComponentsBuilder.
			 fromCurrentRequest()
			 .path("/contact/{id}").
			 buildAndExpand(id).toUri();
	 
	 return ResponseEntity.created(uri).body(contact);
	 
 }
 

}

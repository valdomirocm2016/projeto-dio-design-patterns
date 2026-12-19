package one.digitalinnovation.gof.config;

import java.util.ArrayList;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import one.digitalinnovation.gof.model.Cliente;
import one.digitalinnovation.gof.model.ClienteRepository;
import one.digitalinnovation.gof.model.Contato;
import one.digitalinnovation.gof.model.ContatoRepository;
import one.digitalinnovation.gof.model.Endereco;
import one.digitalinnovation.gof.model.EnderecoRepository;
import one.digitalinnovation.gof.model.StatusContato;
import one.digitalinnovation.gof.model.TipoContato;


@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner{
	
	
	@Autowired
	ClienteRepository clienteRepository;
	
	@Autowired
	ContatoRepository contatoRepository;
	
	@Autowired
	EnderecoRepository enderecoRepository;
	
	
	

	@Override
	public void run(String... args) throws Exception {
		
	
		
		System.out.println("================================");
	    System.out.println("INICIANDO CARGA DE DADOS DE TESTE");
	    System.out.println("================================");
		
		Endereco endereco1 = new Endereco("38400100", "Avenida Afonso Pena", "Lado par",
			    "Centro", "Uberlândia", "MG", "3170206", "", "34", "5403");

			Endereco endereco2 = new Endereco(
			    "01310100", "Avenida Paulista", "Até 610 - lado par",
			    "Bela Vista", "São Paulo", "SP", "3550308", "1004", "11", "7107"
			);

			Endereco endereco3 = new Endereco(
			    "30130100", "Avenida Afonso Pena", "Lado par",
			    "Centro", "Belo Horizonte", "MG", "3106200", "", "31", "4123"
			);

			Endereco endereco4 = new Endereco(
			    "20040020", "Rua da Assembleia", "Lado par",
			    "Centro", "Rio de Janeiro", "RJ", "3304557", "", "21", "6001"
			);

			Endereco endereco5 = new Endereco(
			    "70040010", "Praça dos Três Poderes", "",
			    "Zona Cívico-Administrativa", "Brasília", "DF", "5300108", "", "61", "9701"
			);
		
			enderecoRepository.saveAll(Arrays.asList(endereco1,endereco2,endereco3,endereco4,endereco5));
			
			Cliente c1= new Cliente(null,"João da Silva", endereco1, new ArrayList<>());
			Cliente c2= new Cliente(null,"Pedro Santos", endereco2, new ArrayList<>());
			Cliente c3= new Cliente(null,"Valdomiro", endereco3, new ArrayList<>());
			
			
		
			clienteRepository.saveAll(Arrays.asList(c1,c2,c3));
			
			Contato contato1 = new Contato(
				    null, "João Silva", TipoContato.PRINCIPAL,
				    StatusContato.ATIVO, "(34) 99999-1111",
				    "joao@email.com", c1
				);

				Contato contato2 = new Contato(
				    null, "Maria Oliveira", TipoContato.SECUNDARIO,
				    StatusContato.ATIVO, "(34) 99999-2222",
				    "maria@email.com", c1
				);

				Contato contato3 = new Contato(
				    null, "Pedro Santos", TipoContato.SECUNDARIO,
				    StatusContato.INATIVO, "(11) 99999-3333",
				    "pedro@email.com", c2
				);

				Contato contato4 = new Contato(
				    null, "Ana Costa", TipoContato.PRINCIPAL,
				    StatusContato.ATIVO, "(31) 99999-4444",
				    "ana@email.com", c2
				);

				Contato contato5 = new Contato(
				    null, "Carlos Souza", TipoContato.SECUNDARIO,
				    StatusContato.ATIVO, "(21) 99999-5555",
				    "carlos@email.com", c3
				);
				
			
				contatoRepository.saveAll(Arrays.asList(contato1,contato2,contato3,contato4,contato5));
				
				System.out.println("Clientes: " + clienteRepository.count());
			    System.out.println("Contatos: " + contatoRepository.count());
			    System.out.println("Endereços: " + enderecoRepository.count());

			    System.out.println("================================");
			    System.out.println("CARGA DE DADOS FINALIZADA");
			    System.out.println("================================");
			
		
		
		
	}

}

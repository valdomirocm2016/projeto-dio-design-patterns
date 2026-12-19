package one.digitalinnovation.gof.model;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface ContatoRepository  extends JpaRepository<Contato, Long> {

}

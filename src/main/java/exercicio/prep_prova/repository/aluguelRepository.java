package exercicio.prep_prova.repository;

import exercicio.prep_prova.model.Aluguel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface aluguelRepository extends JpaRepository <Aluguel, Long> {
}

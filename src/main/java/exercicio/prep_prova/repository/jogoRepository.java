package exercicio.prep_prova.repository;
import exercicio.prep_prova.model.Jogo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface jogoRepository extends JpaRepository<Jogo, Long> {
}

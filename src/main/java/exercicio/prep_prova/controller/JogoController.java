package exercicio.prep_prova.controller;

import exercicio.prep_prova.model.Jogo;
import exercicio.prep_prova.repository.jogoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jogos")
public class JogoController {
    //Anotação para que vai instruit o Spring a procurar uma instãncia pronta
    @Autowired
    private jogoRepository repository;

    @PostMapping
    public Jogo salvar(@RequestBody Jogo jogo){
        return repository.save(jogo);
    }
    @GetMapping
    public List<Jogo> listar(){
        return repository.findAll();
    }

}

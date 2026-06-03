package exercicio.prep_prova.controller;

import exercicio.prep_prova.model.Aluguel;
import exercicio.prep_prova.repository.aluguelRepository;
import exercicio.prep_prova.repository.jogoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/alugueis")

    public class AluguelController {
        //Anotação para que vai instruir o Spring a procurar uma instãncia pronta
        @Autowired
        private aluguelRepository repository;

        @PostMapping
        public Aluguel salvar(@RequestBody Aluguel aluguel){
            return repository.save(aluguel);
        }
        @GetMapping
        public List<Aluguel> listar(){
            return repository.findAll();
        }

    }


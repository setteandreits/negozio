package com.example.scarpe.negozio.Coontrollers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.scarpe.negozio.Entity.ClientiEntity;
import com.example.scarpe.negozio.Repository.ClientiRepository;
import com.example.scarpe.negozio.dto.ArticoliDto;
import com.example.scarpe.negozio.dto.CategoriaDto;
import com.example.scarpe.negozio.dto.ScontriniDto;
import com.example.scarpe.negozio.service.NegozioService;

@RestController
@RequestMapping("/api")
public class NegozioControllers {
	
    private ClientiRepository clientiRepository;
    private final NegozioService negozioService;
    public NegozioControllers(ClientiRepository clientiRepository,NegozioService negozioService) {
		super();
		this.clientiRepository = clientiRepository;
		this.negozioService = negozioService;
	}

	// Ottieni tutti i clienti
    @GetMapping
    public List<ClientiEntity> getAllClienti() {
        return clientiRepository.findAll();
    }

    // Ottieni un singolo cliente per ID
    @GetMapping("/{id}")
    public ClientiEntity getClienteById(@PathVariable Integer id) {
        return clientiRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente non trovato con id: " + id));
    }
    //ottieni un articoli
    @GetMapping("/articoli")
    public List<ArticoliDto> getAllArticoli() {
        return negozioService.findAllArticoli(); 
    }
  //ottieni un articoli per id 
    @GetMapping("/articoli/{id}")
    public ArticoliDto getArticoloById(@PathVariable Long id) {
        return negozioService.findArticoloById(id);
    }
 // CERCA CATEGORIE 
  //ottieni perr categoria
    @GetMapping("/categoria")
    public List<CategoriaDto> getAllCategorie() {
        return negozioService.findAllCategorie();
    }

  //ottieni un scontrini
    @GetMapping("/scontrini")
    public List<ScontriniDto> getAllScontrini() {
        // Dovrai implementare questo metodo nel Service
        return null; 
    }
    // Crea un nuovo cliente
    @PostMapping
    public ClientiEntity createCliente(@RequestBody ClientiEntity cliente) {
        return clientiRepository.save(cliente);
    }
    
    

//aggiunge articoli
    @PostMapping("/articoli")
    public ArticoliDto createArticolo(@RequestBody ArticoliDto articoloDto) {
        return negozioService.saveArticolo(articoloDto);
    }
  //aggiunge categoria
    @PostMapping("/categoria")
    public CategoriaDto createCategoria(@RequestBody CategoriaDto categoriaDto) {
        return negozioService.saveCategoria(categoriaDto);
    }
  //aggiunge scontrini
    @PostMapping("/scontrini")
    public ScontriniDto createScontrino(@RequestBody ScontriniDto scontrinoDto) {
        return negozioService.creaScontrino(scontrinoDto);
    }

    // Aggiorna un cliente esistente
    @PutMapping("/{id}")
    public ClientiEntity updateCliente(@PathVariable Integer id, @RequestBody ClientiEntity clienteDetails) {
        ClientiEntity cliente = clientiRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente non trovato"));
        
        cliente.setNome(clienteDetails.getNome());
        cliente.setCognome(clienteDetails.getCognome());
        cliente.setEmail(clienteDetails.getEmail());
        cliente.setPunti_fedelta(clienteDetails.getPunti_fedelta());
        
        return clientiRepository.save(cliente);
    }

    // Elimina un cliente
    @DeleteMapping("/{id}")
    public String deleteCliente(@PathVariable Integer id) {
        clientiRepository.deleteById(id);
        return "Cliente eliminato con successo!";
    }
}
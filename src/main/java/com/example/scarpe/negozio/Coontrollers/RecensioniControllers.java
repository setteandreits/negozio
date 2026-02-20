package com.example.scarpe.negozio.Coontrollers;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.example.scarpe.negozio.dto.RecensioneDto;
import com.example.scarpe.negozio.service.NegozioServiceInterface;

@RestController
@RequestMapping("/api/recensioni")
public class RecensioniControllers {

    private final NegozioServiceInterface negozioService;

   
    public RecensioniControllers(NegozioServiceInterface negozioService) {
        this.negozioService = negozioService;
    }

    // Ottieni tutte le recensioni
    @GetMapping
    public List<RecensioneDto> getAllRecensioni() {
        return negozioService.findAllRecensioni();
    }

    // Ottieni recensioni per un articolo specifico
    @GetMapping("/articolo/{idArt}")
    public List<RecensioneDto> getRecensioniByArticolo(@PathVariable Long idArt) {
        return negozioService.findRecensioniByArticolo(idArt);
    }

    // Aggiungi una nuova recensione
    @PostMapping
    public RecensioneDto addRecensione(@RequestBody RecensioneDto recensioneDto) {
        return negozioService.addRecensione(recensioneDto);
    }
}
package com.example.scarpe.negozio.service;

import java.util.List;
import com.example.scarpe.negozio.dto.*;

public interface NegozioServiceInterface {
    // Restituisce tutti gli articoli del negozio
    List<ArticoliDto> findAllArticoli();
    // Restituisce un articolo cercandolo tramite ID
    ArticoliDto findArticoloById(Long id);
 // Restituisce tutte le categorie
    List<CategoriaDto> findAllCategorie();
    // Restituisce tutti gli scontrini
    List<ScontriniDto> findAllScontrini();
 // Restituisce tutti gli articoli presenti in uno scontrino
    List<ArticoliDto> findArticoliByScontrino(int id_sc);
    ClientiDto findClienteByEmail(String email);

    // Salvataggi (POST)
    ArticoliDto saveArticolo(ArticoliDto articoloDto);
    CategoriaDto saveCategoria(CategoriaDto categoriaDto);
    ScontriniDto creaScontrino(ScontriniDto scontrinoDto);
    
    // Altre operazioni
    void aggiornaGiacenza(int id_art, int quantita);
    void aggiungiPunti(int id_cli, int punti);
    
    // Recensioni MongoDB
    List<RecensioneDto> findAllRecensioni();
    List<RecensioneDto> findRecensioniByArticolo(Long idArt);
    RecensioneDto addRecensione(RecensioneDto recensioneDto);
}
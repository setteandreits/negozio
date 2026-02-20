package com.example.scarpe.negozio.service;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.modelmapper.ModelMapper;

import com.example.scarpe.negozio.Repository.*;
import com.example.scarpe.negozio.dto.*;
import com.example.scarpe.negozio.Entity.*;

@Service
public class NegozioService implements NegozioServiceInterface {

    private final ModelMapper modelMapper;
    private final NegozioRepository negozioRepository;
    private final RecensioneRepository recensioneRepository;
    private final ClientiRepository clientiRepository;

    
    public NegozioService(ModelMapper modelMapper, 
                          NegozioRepository negozioRepository,
                          RecensioneRepository recensioneRepository,
                          ClientiRepository clientiRepository) {
        this.modelMapper = modelMapper;
        this.negozioRepository = negozioRepository;
        this.recensioneRepository = recensioneRepository;
        this.clientiRepository = clientiRepository;
    }

    
    @Override
    public List<ArticoliDto> findAllArticoli() {
        return negozioRepository.findAll().stream()// Prende tutti gli articoli dal database,Trasforma la lista in stream
                .map(this::convertToDto)// Converte ogni Entity in DTO
                .collect(Collectors.toList());// Riconverte in lista
    }

    @Override
    public ArticoliDto findArticoloById(Long id) {
        ArticoliEntity articolo = negozioRepository.findByIdArt(id);//cerca per id 
        return convertToDto(articolo); // converte in dto 
    }

    @Override
    public ArticoliDto saveArticolo(ArticoliDto dto) {
        ArticoliEntity entity = modelMapper.map(dto, ArticoliEntity.class);// Converte DTO in Entity
        ArticoliEntity saved = negozioRepository.save(entity);// Salva nel database
        return modelMapper.map(saved, ArticoliDto.class);// Riconverte in DTO e restituisce
    }

    
    @Override
    public List<CategoriaDto> findAllCategorie() {
    	// Restituisce lista vuota (non ancora implementato)
        return List.of(); 
    }

    @Override
    public CategoriaDto saveCategoria(CategoriaDto dto) {
        
        return dto; 
    }


    @Override
    public List<RecensioneDto> findAllRecensioni() {
        return recensioneRepository.findAll().stream()// Prende tutte le recensioni
                .map(e -> modelMapper.map(e, RecensioneDto.class))
                .collect(Collectors.toList());// Ritorna lista
    }

    @Override
    public RecensioneDto addRecensione(RecensioneDto dto) {
        RecensioneEntity entity = modelMapper.map(dto, RecensioneEntity.class);
        RecensioneEntity saved = recensioneRepository.save(entity);
        return modelMapper.map(saved, RecensioneDto.class);
    }


    @Override
    public ScontriniDto creaScontrino(ScontriniDto dto) {
        
        return dto;
    }

    @Override public List<ScontriniDto> findAllScontrini() { return List.of(); }
    
    
    @Override public List<ArticoliDto> findArticoliByScontrino(int id_sc) { return List.of(); }
  
    
    @Override public ClientiDto findClienteByEmail(String email) { return null; }
    
    
    @Override public void aggiornaGiacenza(int id_art, int quantita) {}
    
    
    @Override public void aggiungiPunti(int id_cli, int punti) {}
    
    
    @Override public List<RecensioneDto> findRecensioniByArticolo(Long idArt) { return List.of(); }

    private ArticoliDto convertToDto(ArticoliEntity articolo) {
        return (articolo != null) ? modelMapper.map(articolo, ArticoliDto.class) : null;
    }
}
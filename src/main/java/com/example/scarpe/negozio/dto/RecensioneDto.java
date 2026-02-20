package com.example.scarpe.negozio.dto;
import lombok.Data;

@Data
public class RecensioneDto {
    private String id;
    private Long idArticolo;
    private String commento;
    private int stelle;
}
package com.example.scarpe.negozio.dto;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import lombok.Data;

@Data
public class DettScontriniDto {

    private int id_dett_sc;

    private int id_sc;

    private int id_art;

    private int quantita;
	

    private double prezzo_unitario;
	
}

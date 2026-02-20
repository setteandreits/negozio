package com.example.scarpe.negozio.dto;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
@Getter 
@Setter
public class ArticoliDto {
	private Long idArt;
	private String codice;
	
	private String descrizione;
	private int prezzo_base;
	private int id_iva;
	private String id_categoria;
}

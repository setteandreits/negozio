package com.example.scarpe.negozio.dto;
import lombok.Data;

@Data
public class ClientiDto {
	private int id_cli;
	private String nome;
	private String cognome;
	private String email;
	private int punti_fedelta;
}

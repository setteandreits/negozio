package com.example.scarpe.negozio.dto;

import java.util.Date;
import lombok.Data;

@Data
public class ScontriniDto {
	private int id_sc;
	private Date  data_ora;
	private int id_cli;
	private double totale_euro;
	
}

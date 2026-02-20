package com.example.scarpe.negozio.dto;

import java.util.Date;
import lombok.Data;

@Data
public class MovimentiDto {
	  private Integer id;

	    private String tipo_mov;
	    private Integer quantita;
	    private Date data_mov;
}

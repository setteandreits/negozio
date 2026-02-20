package com.example.scarpe.negozio.Entity;

import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@Document(collection = "recensioni")
public class RecensioneEntity {
	@Id
    private String id; 
    private Long idArticolo; 
    private String commento;
    private int stelle;
}

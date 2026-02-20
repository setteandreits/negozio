package com.example.scarpe.negozio.Entity;

import java.util.HashSet;
import java.util.Set;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor

@Table(name="iva")
public class IvaEntity {

	@Id
	@Column(name="id_iva")
	private int id_iva;
	@Column(name="aliquota")
	private int aliquota;
	@Column(name="descrizione")
	private String descrizione;
	
	@OneToMany(mappedBy = "iva")
	private Set<ArticoliEntity>articoli =new HashSet<>();
	

}

package com.example.scarpe.negozio.Entity;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name="categoria")
public class CategoriaEntity {



	@Id
	@Column(name="id_cat")
	private Long id_cat;
	
	@Column
	private String nome;
	
	@OneToMany(mappedBy = "categoria")
	private Set<ArticoliEntity> articoli = new HashSet<>();
}

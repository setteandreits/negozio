package com.example.scarpe.negozio.Entity;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor

@Table(name="scontrini")
public class ScontriniEntity {


	@Id
	@Column(name="id_sc")
	private int id_sc;
   @Temporal(TemporalType.DATE)
	@Column(name="data_ora")
	private Date  data_ora;

	@Column(name="totale_euro")
	private double totale_euro;
	

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cli")
    private ClientiEntity cliente;

    @OneToMany(mappedBy = "scontrino",
               cascade = CascadeType.ALL,
               orphanRemoval = true)
    private Set<DettScontriniEntity> dettagli = new HashSet<>();

}

	

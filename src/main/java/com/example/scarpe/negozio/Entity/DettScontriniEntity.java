package com.example.scarpe.negozio.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name="dettscontrini")

public class DettScontriniEntity {

    @Id
    @Column(name="id_dett_sc")
    private int id_dett_sc;

   

    @Column(name="quantita")
    private int quantita;
    
    @Column(name="prezzo_unitario")
    private double prezzo_unitario;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_sc", insertable = false, updatable = false)
    private ScontriniEntity scontrino;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idArt", insertable = false, updatable = false)
    private ArticoliEntity articolo;
}
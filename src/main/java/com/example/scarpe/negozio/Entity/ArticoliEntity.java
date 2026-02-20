package com.example.scarpe.negozio.Entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*; // Questo importa l'Id corretto (jakarta.persistence.Id)
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Entity
@Table(name="Articoli")
public class ArticoliEntity {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_art")
    private Long idArt;

    @Column(name="codice")
    private String codice;

    @Column(name="descrizione")
    private String descrizione;

    @Column(name="prezzo_base")
    private Double prezzo_base;

   
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_iva")
    private IvaEntity iva;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_categoria") 
    private CategoriaEntity categoria;
    @OneToMany(mappedBy = "articolo")
    private Set<DettScontriniEntity> dettagli = new HashSet<>();
 // Rappresenta tutte le righe dei vari scontrini in cui compare questo specifico articolo.
    @OneToMany(mappedBy = "articolo")
    private Set<MovimentiEntity> movimenti = new HashSet<>();
 // Rappresenta lo storico di tutti i movimenti di magazzino (carico/scarico) di questo articolo.
   }
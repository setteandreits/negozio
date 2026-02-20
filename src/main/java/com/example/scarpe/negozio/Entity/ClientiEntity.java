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
@Entity
@Table(name = "clienti")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientiEntity {

    @Id
    @Column(name = "id_cli")
    private Integer id_cli;

    private String nome;
    private String cognome;
    private String email;
    private Integer punti_fedelta;
  
    @OneToMany(mappedBy = "cliente")
    private Set<ScontriniEntity> scontrini = new HashSet<>();
    
//    @OneToMany(mappedBy = "cliente")
//    private Set<ScontriniEntity> scontrini = new HashSet<>();
}



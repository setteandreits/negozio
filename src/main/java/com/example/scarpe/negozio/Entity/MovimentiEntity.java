package com.example.scarpe.negozio.Entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@Table(name = "movimenti")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovimentiEntity {

    @Id
    @Column(name = "id_mov")
    private Integer id_mov;

    private String tipo_mov;
    private Integer quantita;

    @Temporal(TemporalType.DATE)
    private Date data_mov;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idArt")
    private ArticoliEntity articolo;
}

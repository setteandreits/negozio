package com.example.scarpe.negozio.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

// Import delle tue Entity (assicurati che i percorsi siano corretti)
import com.example.scarpe.negozio.Entity.ArticoliEntity;
import com.example.scarpe.negozio.Entity.ScontriniEntity;
import com.example.scarpe.negozio.Entity.DettScontriniEntity;

@Repository 
public interface NegozioRepository extends JpaRepository<ArticoliEntity, Long> {

  //recupero di tutti gli articoli
    default List<ArticoliEntity> getAllArticoli() {
        return findAll();
    }
//riceca per id 
    ArticoliEntity findByIdArt(Long id);

    //se id dell'articolo non esiste, lo crea, se esiste l'aggiona
    default ArticoliEntity salvaArticoli(ArticoliEntity articolo) {
        return save(articolo);
    }

    //fa  la query per quei dettagli che appartengono allo scontrino
    @Query("SELECT d.articolo FROM DettScontriniEntity d WHERE d.scontrino.id_sc = :idSc")
    List<ArticoliEntity> findArticoliByScontrino(@Param("idSc") int idSc);
}
package com.example.scarpe.negozio.Repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.scarpe.negozio.Entity.RecensioneEntity;

@Repository
public interface RecensioneRepository extends MongoRepository<RecensioneEntity, String> {
    List<RecensioneEntity> findByIdArticolo(Long idArticolo);
}

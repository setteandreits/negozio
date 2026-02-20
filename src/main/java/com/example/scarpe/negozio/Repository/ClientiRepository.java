package com.example.scarpe.negozio.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.scarpe.negozio.Entity.ClientiEntity;
public interface ClientiRepository extends JpaRepository <ClientiEntity , Integer> {

}

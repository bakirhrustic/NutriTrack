package org.example.nutritrack.repository;

import org.example.nutritrack.model.Obrok;
import org.example.nutritrack.model.StavkaObroka;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StavkaObrokaRepository extends JpaRepository<StavkaObroka, Long> {

    List<StavkaObroka> findByObrok(Obrok obrok);
}

package br.mackenzie.RatingMusic.repository;

import br.mackenzie.RatingMusic.model.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository

public interface RatingRepository extends JpaRepository<Rating, UUID> {
    List<Rating> findByUserId(UUID id);

    List<Rating> findBySongId(UUID songId);
}

package br.mackenzie.RatingMusic.repository;

import br.mackenzie.RatingMusic.model.Artist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository

public interface ArtistRepository extends JpaRepository<Artist, UUID> {
    List<Artist> findByNameContainingIgnoreCaseAndCountryContainingIgnoreCase(String name, String country);

    List<Artist> findByNameContainingIgnoreCase(String name);

    List<Artist> findByCountryContainingIgnoreCase(String country);
}

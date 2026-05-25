package br.mackenzie.RatingMusic.controller.dto;

import br.mackenzie.RatingMusic.model.Rating;
import br.mackenzie.RatingMusic.model.Song;
import br.mackenzie.RatingMusic.model.User;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.UUID;

public record RatingDTO(
        UUID id,

        @NotNull(message = "Usuário é obrigatorio!")
        UUID userId,

        @NotNull(message = "Musica é obrigatorio!")
        UUID songId,

        @Min(value = 1, message = "A nota deve ser no minimo 1!")
        @Max(value = 5, message = "A nota deve ser no maximo 5!")
        int score,

        @Size(max = 100, message = "A resenha deve conter no maximo 100 caracteres!")
        String review,

        LocalDateTime ratedAt
) {

        public static RatingDTO fromEntity(Rating rating){
                return new RatingDTO(
                        rating.getId(),
                        rating.getUser().getId(),
                        rating.getSong().getId(),
                        rating.getScore(),
                        rating.getReview(),
                        rating.getRatedAt()
                );
        }

        public Rating toEntity(User user, Song song) {
                Rating rating = new Rating();
                rating.setId(this.id());
                rating.setUser(user);
                rating.setSong(song);
                rating.setScore(this.score());
                rating.setReview(this.review());
                rating.setRatedAt(this.ratedAt() != null ? this.ratedAt() : LocalDateTime.now());
                return rating;
        }
}

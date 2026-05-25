package br.mackenzie.RatingMusic.controller.dto;

import br.mackenzie.RatingMusic.model.Album;
import br.mackenzie.RatingMusic.model.Artist;
import br.mackenzie.RatingMusic.model.Rating;
import br.mackenzie.RatingMusic.model.Song;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.Year;
import java.util.List;
import java.util.UUID;

public record SongDTO(
        UUID id,
        @NotBlank(message = "O nome da musica é obrigatorio!")
        @Size(min = 1, max = 50, message = "Quantidade de caracteres invalida!")
        String title,

        @NotNull(message = "O genero da musica é obrigatorio!")
        @Size(min = 1, max = 50, message = "Quantidade de caracteres invalida!")
        String genre,

        @Past(message = "A data de lançamento deve ser no passado!")
        @Size(min = 1, max = 50, message = "Quantidade de caracteres invalida!")
        Year releaseYear,

        @NotNull(message = "O id do artista é obrigatorio!")
        @Size(min = 1, max = 50, message = "Quantidade de caracteres invalida!")
        UUID artistId,

        String artistName,

        List<RatingDTO> ratings
) {

    public static SongDTO fromEntity(Song song){

        List<RatingDTO> ratings = song.getRatings()
                .stream()
                .map(rating -> new RatingDTO(
                        rating.getId(),
                        rating.getUser().getId(),
                        rating.getSong().getId(),
                        rating.getScore(),
                        rating.getReview(),
                        rating.getRatedAt()))
                .toList();

        return new SongDTO(
                song.getId(),
                song.getTitle(),
                song.getGenre(),
                song.getReleaseYear(),
                song.getArtist().getId(),
                song.getArtist().getName(),
                ratings);
    }

        public Song toEntity(Artist artist, List<Album> albums) {
            Song song = new Song();
            song.setId(this.id());
            song.setTitle(this.title());
            song.setGenre(this.genre());
            song.setReleaseYear(this.releaseYear());
            song.setArtist(artist);
            song.setAlbums(albums);
            return song;
        }
}

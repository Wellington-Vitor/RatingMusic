package br.mackenzie.RatingMusic.controller.dto;

import br.mackenzie.RatingMusic.model.Artist;
import br.mackenzie.RatingMusic.model.Song;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public record ArtistDTO(
        UUID id,

        @NotBlank(message = "O nome do artista é obrigatorio!")
        @Size(min = 1, max = 50, message = "Quantidade de caracteres invalida!")
        String name,

        @NotBlank(message = "O país do artista é obrigatorio!")
        @Size(min = 1, max = 50, message = "Quantidade de caracteres invalida!")
        String country,

        List<UUID> songIds
) {

    public static ArtistDTO fromEntity(Artist artist){
        return new ArtistDTO(
                artist.getId(),
                artist.getName(),
                artist.getCountry(),
                artist.getSongs() != null
                        ? artist.getSongs().stream()
                        .map(Song::getId)
                        .collect(Collectors.toList())
                        : List.of()
        );
    }

    public Artist toEntity(List<Song> songs){
        Artist artist = new Artist();
        artist.setId(this.id());
        artist.setName(this.name());
        artist.setCountry(this.country());
        artist.setSongs(songs);
        return artist;
    }
}

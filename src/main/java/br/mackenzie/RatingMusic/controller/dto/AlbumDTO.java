package br.mackenzie.RatingMusic.controller.dto;

import java.time.Year;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import br.mackenzie.RatingMusic.model.Album;
import br.mackenzie.RatingMusic.model.Song;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AlbumDTO(
        UUID id,

        @NotBlank(message = "Nome do album é obrigatorio!")
        @Size(min = 1, max = 50, message = "Quantidade de caracteres invalida!")
        String name,
        Year releaseYear,
        List<SongDTO> songs
) {
    public static AlbumDTO fromEntity(Album album) {
     return new AlbumDTO(
             album.getId(),
             album.getName(),
             album.getReleaseYear(),
             album.getSongs().stream()
                     .map(SongDTO::fromEntity)
                     .collect(Collectors.toList())
     );
    }

    public Album toEntity(List<Song> songs) {
        Album album = new Album();
        album.setId(this.id());
        album.setName(this.name());
        album.setReleaseYear(this.releaseYear());
        album.setSongs(songs);
        return album;
    }

}

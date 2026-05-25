package br.mackenzie.RatingMusic;

import br.mackenzie.RatingMusic.model.*;
import br.mackenzie.RatingMusic.repository.*;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class RatingMusicApplicationTests {


	@Autowired private SongRepository songRepository;
	@Autowired private ArtistRepository artistRepository;
	@Autowired private AlbumRepository albumRepository;
	@Autowired private UserRepository userRepository;
	@Autowired private RatingRepository ratingRepository;

	@Test
	void contextLoads() {
	}

	@Test
	@Transactional
	void testeUserRating(){
		User user = new User(null,"Felipe","Felipe@gmail.com","123");
		userRepository.save(user);

		Artist artist = new Artist(null,"Bring me The Horizon","UK",new ArrayList<>());
		artistRepository.save(artist);

		Song song = new Song(null, "King slayer", "Rock", Year.of(2001), artist,new ArrayList<>());
		songRepository.save(song);

		Rating rating = new Rating(null, user, song, 5, "Amazing song", LocalDateTime.now());
		ratingRepository.save(rating);

		List<Rating> userRatings = ratingRepository.findByUserId(user.getId());
		assertFalse(userRatings.isEmpty());
		assertEquals(5, userRatings.getFirst().getScore());
	}

	@Test
	@Transactional
	void testeSongAndAlbum() {
		Artist artist = new Artist(null,"System of a Down","USA",new ArrayList<>());
		artistRepository.save(artist);

		Album album1 = new Album(null,"Toxicity", Year.of(2001), new ArrayList<>());
		Album album2 = new Album(null,"Mesmerizer", Year.of(2001), new ArrayList<>());
		albumRepository.saveAll(List.of(album1, album2));

		Song song1 = new Song(null, "Toxicity", "Rock", Year.of(2001), artist,new ArrayList<>());
		Song song2 = new Song(null, "Radio/Video", "Rock", Year.of(2001), artist,new ArrayList<>());
		Song song3 = new Song(null, "Cigaro", "Rock", Year.of(2001), artist,new ArrayList<>());

		album1.addSong(song1);
		album2.addSong(song2);
		album2.addSong(song3);

		albumRepository.saveAll(List.of(album1,album2));

		Album foundAlbum1 = albumRepository.findById(album1.getId()).orElseThrow(null);
		Album foundAlbum2 = albumRepository.findById(album2.getId()).orElseThrow(null);;

		assertNotNull(foundAlbum1);
		assertNotNull(foundAlbum2);
		assertNotNull(foundAlbum1.getSongs());
		assertNotNull(foundAlbum2.getSongs());
		assertEquals(1, foundAlbum1.getSongs().size());
		assertEquals(2, foundAlbum2.getSongs().size());
	}

}

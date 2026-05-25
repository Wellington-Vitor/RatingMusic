package br.mackenzie.RatingMusic.config;

import br.mackenzie.RatingMusic.model.*;
import br.mackenzie.RatingMusic.repository.*;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.Year;
import java.util.List;

@Component
@AllArgsConstructor
public class DataInitializer {

    private final ArtistRepository artistRepository;
    private final AlbumRepository albumRepository;
    private final SongRepository songRepository;
    private final UserRepository userRepository;
    private final RatingRepository ratingRepository;

    @PostConstruct
    public void init(){

        if (artistRepository.count() > 0 || albumRepository.count() > 0 || songRepository.count() > 0) {
            return;
        }

        Artist beatles = new Artist();
        beatles.setName("The Beatles");
        beatles.setCountry("UK");

        Artist u2 = new Artist();
        u2.setName("U2");
        u2.setCountry("Ireland");

        artistRepository.saveAll(List.of(beatles, u2));

        Album abbeyRoad = new Album();
        abbeyRoad.setName("Abbey Road");
        abbeyRoad.setReleaseYear(Year.of(1969));

        Album joshuaTree = new Album();
        joshuaTree.setName("The Joshua Tree");
        joshuaTree.setReleaseYear(Year.of(1987));

        Album revolver = new Album();
        revolver.setName("Revolver");
        revolver.setReleaseYear(Year.of(1966));

        Album war = new Album();
        war.setName("War");
        war.setReleaseYear(Year.of(1983));

        albumRepository.saveAll(List.of(abbeyRoad, joshuaTree, revolver, war));

        Song comeTogether = new Song();
        comeTogether.setTitle("Come Together");
        comeTogether.setGenre("Rock");
        comeTogether.setReleaseYear(Year.of(1969));
        comeTogether.setArtist(beatles);
        comeTogether.getAlbums().add(abbeyRoad);

        Song withOrWithoutYou = new Song();
        withOrWithoutYou.setTitle("With or Without You");
        withOrWithoutYou.setGenre("Rock");
        withOrWithoutYou.setReleaseYear(Year.of(1987));
        withOrWithoutYou.setArtist(u2);
        withOrWithoutYou.getAlbums().add(joshuaTree);

        Song eleanorRigby = new Song();
        eleanorRigby.setTitle("Eleanor Rigby");
        eleanorRigby.setGenre("Rock");
        eleanorRigby.setReleaseYear(Year.of(1966));
        eleanorRigby.setArtist(beatles);
        eleanorRigby.getAlbums().add(revolver);

        Song yellowSubmarine = new Song();
        yellowSubmarine.setTitle("Yellow Submarine");
        yellowSubmarine.setGenre("Rock");
        yellowSubmarine.setReleaseYear(Year.of(1966));
        yellowSubmarine.setArtist(beatles);
        yellowSubmarine.getAlbums().add(revolver);

        Song sundayBloodySunday = new Song();
        sundayBloodySunday.setTitle("Sunday Bloody Sunday");
        sundayBloodySunday.setGenre("Rock");
        sundayBloodySunday.setReleaseYear(Year.of(1983));
        sundayBloodySunday.setArtist(u2);
        sundayBloodySunday.getAlbums().add(war);

        songRepository.saveAll(List.of(eleanorRigby, yellowSubmarine, sundayBloodySunday));
        songRepository.saveAll(List.of(comeTogether, withOrWithoutYou));

        User user1 = new User();
        user1.setName("Miguel");
        user1.setEmail("miguel@example.com");
        user1.setPassword("123");

        User user2 = new User();
        user2.setName("Raposo");
        user2.setEmail("raposo@example.com");
        user2.setPassword("123");

        User user3 = new User();
        user3.setName("Tyu");
        user3.setEmail("tyu@example.com");
        user3.setPassword("123");

        userRepository.saveAll(List.of(user1, user2, user3));

        Rating rating1 = new Rating();
        rating1.setUser(user1);
        rating1.setSong(comeTogether);
        rating1.setReview("Amazing song!");
        rating1.setScore(5);

        Rating rating2 = new Rating();
        rating2.setUser(user2);
        rating2.setSong(withOrWithoutYou);
        rating2.setReview("Great song!");
        rating2.setScore(4);

        Rating rating3 = new Rating();
        rating3.setUser(user1);
        rating3.setSong(eleanorRigby);
        rating3.setReview("Classic!");
        rating3.setScore(5);

        Rating rating4 = new Rating();
        rating4.setUser(user2);
        rating4.setSong(sundayBloodySunday);
        rating4.setReview("Powerful song!");
        rating4.setScore(4);

        Rating rating5 = new Rating();
        rating5.setUser(user3);
        rating5.setSong(yellowSubmarine);
        rating5.setReview("Fun song!");
        rating5.setScore(3);

        Rating rating6 = new Rating();
        rating6.setUser(user3);
        rating6.setSong(eleanorRigby);
        rating6.setReview("Not my favorite.");
        rating6.setScore(2);

        Rating rating7 = new Rating();
        rating7.setUser(user2);
        rating7.setSong(eleanorRigby);
        rating7.setReview("Overrated.");
        rating7.setScore(2);

        ratingRepository.saveAll(List.of(rating1, rating2, rating3, rating4, rating5, rating6, rating7));

    }
}

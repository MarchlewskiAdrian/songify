package com.songify.model.album;

import com.songify.model.artist.ArtistEntity;
import com.songify.model.song.SongEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "album")
@NoArgsConstructor
public class AlbumEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private String title;

    @ManyToOne
    @JoinColumn(name = "artist_id", nullable = false)
    private ArtistEntity artist;

    @OneToMany(mappedBy = "album")
    private List<SongEntity> songs = new ArrayList<>();

    private LocalDate releaseDate;
    private String genre;

    public AlbumEntity(String title,
                       ArtistEntity artist,
                       LocalDate releaseDate,
                       String genre) {
        this.title = title;
        this.artist = artist;
        this.releaseDate = releaseDate;
        this.genre = genre;
    }
}


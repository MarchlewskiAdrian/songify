package com.songify.model.song;

import com.songify.model.album.AlbumEntity;
import com.songify.model.artist.ArtistEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "song")
public class SongEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private String title;

    @ManyToOne
    @JoinColumn(name = "artist_id", nullable = false)
    private ArtistEntity artist;

    @ManyToOne
    @JoinColumn(name = "album_id")
    private AlbumEntity album;

    public SongEntity(String title,
                      ArtistEntity artist,
                      AlbumEntity album) {
        this.title = title;
        this.artist = artist;
        this.album = album;
    }

}


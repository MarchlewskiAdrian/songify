package com.songify.model.artist;

import com.songify.model.album.AlbumEntity;
import com.songify.model.song.SongEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "artist")
public class ArtistEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private String nickname;
    private String firstName;
    private String lastName;
    private String origin;

    @OneToMany(mappedBy = "artist")
    private List<AlbumEntity> albums = new ArrayList<>();

    @OneToMany(mappedBy = "artist")
    private List<SongEntity> songs = new ArrayList<>();

    public ArtistEntity(String nickname,
                        String firstName,
                        String lastName,
                        String origin) {
        this.nickname = nickname;
        this.firstName = firstName;
        this.lastName = lastName;
        this.origin = origin;
    }

}



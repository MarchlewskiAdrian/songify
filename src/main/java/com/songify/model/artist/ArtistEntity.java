package com.songify.model.artist;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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



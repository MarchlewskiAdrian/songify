package com.songify.model.artist.edit;

public record ArtistAddDto(
        String nickname,
        String firstName,
        String lastName,
        String origin
) {
}

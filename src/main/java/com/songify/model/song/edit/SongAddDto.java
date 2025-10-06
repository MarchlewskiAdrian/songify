package com.songify.model.song.edit;

public record SongAddDto(String title,
                         Long artistId,
                         Long albumId) {
}

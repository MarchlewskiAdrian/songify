package com.songify.model.song.edit;

public record SongAddDto(String title,
                         String artistNickname,
                         Long albumId) {
}

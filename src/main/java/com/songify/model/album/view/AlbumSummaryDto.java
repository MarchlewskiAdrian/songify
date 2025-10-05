package com.songify.model.album.view;

import com.songify.model.artist.view.ArtistNicknameDto;

import java.time.LocalDate;

public record AlbumSummaryDto(Long id,
                              String title,
                              ArtistNicknameDto artistNickname,
                              LocalDate releaseDate,
                              String genre) {
}

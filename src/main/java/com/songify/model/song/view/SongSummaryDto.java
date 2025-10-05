package com.songify.model.song.view;

import com.songify.model.album.view.AlbumNameDto;
import com.songify.model.artist.view.ArtistNicknameDto;
import io.swagger.v3.oas.annotations.media.Schema;

public record SongSummaryDto(Long id,
                             String title,
                             ArtistNicknameDto artist,
                             @Schema(nullable = true)
                             AlbumNameDto album) {
}

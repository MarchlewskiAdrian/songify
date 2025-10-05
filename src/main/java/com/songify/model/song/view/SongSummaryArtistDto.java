package com.songify.model.song.view;

import com.songify.model.album.view.AlbumNameDto;
import io.swagger.v3.oas.annotations.media.Schema;

public record SongSummaryArtistDto(Long id,
                                   String title,
                                   @Schema(nullable = true)
                                   AlbumNameDto album) {
}

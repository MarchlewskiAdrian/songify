package com.songify.model.album.view;

import com.songify.model.song.view.SongTitleDto;

import java.util.List;

public record AlbumDetailsDto(AlbumSummaryDto summary,
                              List<SongTitleDto> songs) {
}

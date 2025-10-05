package com.songify.model.album.view;

import java.time.LocalDate;

public record AlbumSummaryArtistDto(Long id,
                                    String title,
                                    LocalDate releaseDate,
                                    String genre) {
}

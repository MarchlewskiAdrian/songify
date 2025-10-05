package com.songify.model.artist.view;

import lombok.Builder;

@Builder
public record ArtistSummaryDto(Long id,
                               String nickname,
                               String firstName,
                               String lastName,
                               String origin) {
}

package com.songify.model.song;

import com.songify.model.album.AlbumMapper;
import com.songify.model.album.view.AlbumNameDto;
import com.songify.model.artist.ArtistMapper;
import com.songify.model.artist.view.ArtistNicknameDto;
import com.songify.model.song.view.SongSummaryArtistDto;
import com.songify.model.song.view.SongSummaryDto;
import com.songify.model.song.view.SongTitleDto;

public class SongMapper {

    public static SongSummaryArtistDto mapEntityToSummaryArtist(SongEntity entity) {
        AlbumNameDto albumNameDto = entity.getAlbum() == null
                ? null
                : AlbumMapper.mapEntityToNameDto(entity.getAlbum());

        return new SongSummaryArtistDto(entity.getId(),
                entity.getTitle(),
                albumNameDto);
    }

    public static SongSummaryDto mapEntityToSummary(SongEntity entity) {
        ArtistNicknameDto artistNicknameDto = ArtistMapper.mapEntityToNicknameDto(entity.getArtist());

        AlbumNameDto albumNameDto = entity.getAlbum() == null
                ? null
                : new AlbumNameDto(entity.getAlbum().getId(),
                entity.getAlbum().getTitle());

        return new SongSummaryDto(entity.getId(),
                entity.getTitle(),
                artistNicknameDto,
                albumNameDto);
    }

    public static SongTitleDto mapEntityToTitleDto(SongEntity entity) {
        return new SongTitleDto(entity.getId(), entity.getTitle());
    }

}

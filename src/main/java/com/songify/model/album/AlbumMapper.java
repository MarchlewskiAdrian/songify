package com.songify.model.album;

import com.songify.model.album.edit.AlbumAddDto;
import com.songify.model.album.view.AlbumDetailsDto;
import com.songify.model.album.view.AlbumNameDto;
import com.songify.model.album.view.AlbumSummaryArtistDto;
import com.songify.model.album.view.AlbumSummaryDto;
import com.songify.model.artist.ArtistEntity;
import com.songify.model.artist.ArtistMapper;
import com.songify.model.artist.view.ArtistNicknameDto;
import com.songify.model.song.SongMapper;
import com.songify.model.song.view.SongTitleDto;

import java.util.List;

public class AlbumMapper {

    public static AlbumSummaryDto mapEntityToSummaryDto(AlbumEntity entity) {
        ArtistNicknameDto artistNicknameDto = ArtistMapper.mapEntityToNicknameDto(entity.getArtist());

        return new AlbumSummaryDto(entity.getId(),
                entity.getTitle(),
                artistNicknameDto,
                entity.getReleaseDate(),
                entity.getGenre());
    }

    public static AlbumDetailsDto mapEntityToDetailsDto(AlbumEntity entity) {
        AlbumSummaryDto albumSummaryDto = mapEntityToSummaryDto(entity);
        List<SongTitleDto> songSummaryDtoList = entity.getSongs().stream()
                .map(SongMapper::mapEntityToTitleDto)
                .toList();
        return new AlbumDetailsDto(albumSummaryDto, songSummaryDtoList);
    }

    public static AlbumNameDto mapEntityToNameDto(AlbumEntity entity) {
        return new AlbumNameDto(entity.getId(),
                entity.getTitle());
    }

    public static AlbumEntity mapAddDtoToEntity(AlbumAddDto dto,
                                                ArtistEntity artistEntity) {
        return new AlbumEntity(dto.title(),
                artistEntity,
                List.of(),
                dto.releaseDate(),
                dto.genre());
    }

    public static AlbumSummaryArtistDto mapEntityToSummaryArtistDto(AlbumEntity entity) {
        return new AlbumSummaryArtistDto(entity.getId(),
                entity.getTitle(),
                entity.getReleaseDate(),
                entity.getGenre());
    }

}

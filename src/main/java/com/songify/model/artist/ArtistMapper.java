package com.songify.model.artist;

import com.songify.model.artist.edit.ArtistAddDto;
import com.songify.model.artist.view.ArtistNicknameDto;
import com.songify.model.artist.view.ArtistSummaryDto;

public class ArtistMapper {

    public static ArtistSummaryDto mapEntityToSummary(ArtistEntity entity) {
        return new ArtistSummaryDto(entity.getId(),
                entity.getNickname(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getOrigin());
    }

    public static ArtistEntity mapAddDtoToEntity(ArtistAddDto dto) {
        return new ArtistEntity(dto.nickname(),
                dto.firstName(),
                dto.lastName(),
                dto.origin());
    }

    public static ArtistNicknameDto mapEntityToNicknameDto(ArtistEntity entity){
        return new ArtistNicknameDto(entity.getId(),
                entity.getNickname());
    }

}

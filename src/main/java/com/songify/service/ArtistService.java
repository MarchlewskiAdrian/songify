package com.songify.service;

import com.songify.exception.ArtistNotFoundException;
import com.songify.model.artist.*;
import com.songify.model.artist.edit.ArtistAddDto;
import com.songify.model.artist.view.ArtistSummaryDto;
import com.songify.model.song.SongMapper;
import com.songify.model.song.SongRepository;
import com.songify.model.song.view.SongSummaryArtistDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

@Service
@AllArgsConstructor
public class ArtistService {
    private final ArtistRepository artistRepository;
    private final SongRepository songRepository;

    public List<ArtistSummaryDto> getAll() {
        Stream<ArtistEntity> allArtists = StreamSupport.stream(artistRepository.findAll().spliterator(), false);
        return allArtists.map(ArtistMapper::mapEntityToSummary)
                .toList();
    }

    public ArtistSummaryDto getById(Long id) {
        return artistRepository.findById(id)
                .map(ArtistMapper::mapEntityToSummary)
                .orElseThrow(() -> new ArtistNotFoundException("There is no artist with given id"));
    }

    public List<SongSummaryArtistDto> getSongs(Long id) {
        return songRepository.findByArtist_Id(id)
                .stream()
                .map(SongMapper::mapEntityToSummaryArtist)
                .toList();
    }

    public ArtistSummaryDto add(ArtistAddDto body) {
        ArtistEntity entity = ArtistMapper.mapAddDtoToEntity(body);
        ArtistEntity savedArtist = artistRepository.save(entity);
        return ArtistMapper.mapEntityToSummary(savedArtist);
    }

}

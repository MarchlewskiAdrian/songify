package com.songify.service;

import com.songify.exception.AlbumNotFoundException;
import com.songify.exception.ArtistNotFoundException;
import com.songify.model.album.AlbumEntity;
import com.songify.model.album.AlbumMapper;
import com.songify.model.album.AlbumRepository;
import com.songify.model.album.edit.AlbumAddDto;
import com.songify.model.album.view.AlbumDetailsDto;
import com.songify.model.album.view.AlbumFilter;
import com.songify.model.album.view.AlbumSummaryDto;
import com.songify.model.artist.ArtistEntity;
import com.songify.model.artist.ArtistRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class AlbumService {
    private final AlbumRepository albumRepository;
    private final ArtistRepository artistRepository;

    public List<AlbumSummaryDto> getAll(AlbumFilter filter) {
        return albumRepository.findByFilter(filter).stream()
                .map(AlbumMapper::mapEntityToSummaryDto)
                .toList();
    }

    public AlbumDetailsDto getById(Long id) {
        return albumRepository.findById(id)
                .map(AlbumMapper::mapEntityToDetailsDto)
                .orElseThrow(() -> new AlbumNotFoundException("There is no album with given id"));
    }

    @Transactional
    public AlbumDetailsDto add(AlbumAddDto body) {
        ArtistEntity artistEntity = artistRepository.findById(body.artistId())
                .orElseThrow(() -> new ArtistNotFoundException("There is no artist with given id"));

        AlbumEntity albumEntity = AlbumMapper.mapAddDtoToEntity(body, artistEntity);
        AlbumEntity savedEntity = albumRepository.save(albumEntity);
        return AlbumMapper.mapEntityToDetailsDto(savedEntity);
    }

    @Transactional
    public void delete(Long id) {
        AlbumEntity albumEntity = albumRepository.findById(id)
                .orElseThrow(() -> new AlbumNotFoundException("There is no artist with given id"));
        albumRepository.delete(albumEntity);
    }
}

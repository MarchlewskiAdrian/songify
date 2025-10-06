package com.songify.service;

import com.songify.exception.AlbumNotFoundException;
import com.songify.exception.ArtistNotFoundException;
import com.songify.exception.SongAlreadyAssignedToAlbum;
import com.songify.exception.SongNotFoundException;
import com.songify.model.album.AlbumEntity;
import com.songify.model.album.AlbumRepository;
import com.songify.model.artist.ArtistEntity;
import com.songify.model.artist.ArtistRepository;
import com.songify.model.song.SongEntity;
import com.songify.model.song.SongMapper;
import com.songify.model.song.SongRepository;
import com.songify.model.song.edit.SongAddDto;
import com.songify.model.song.edit.SongAssignToAlbumDto;
import com.songify.model.song.edit.SongEditDto;
import com.songify.model.song.view.SongSummaryDto;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.StreamSupport;

@Service
@AllArgsConstructor
public class SongService {
    private final ArtistRepository artistRepository;
    private final AlbumRepository albumRepository;
    private final SongRepository songRepository;

    public List<SongSummaryDto> getAll() {
        return StreamSupport.stream(songRepository.findAll().spliterator(), false)
                .map(SongMapper::mapEntityToSummary)
                .toList();
    }

    public SongSummaryDto getById(Long id) {
        return songRepository.findById(id)
                .map(SongMapper::mapEntityToSummary)
                .orElseThrow(() -> new SongNotFoundException("Song with given id does not exist"));
    }

    @Transactional
    public SongSummaryDto add(SongAddDto body) {
        ArtistEntity artistEntity = artistRepository.findById(body.artistId())
                .orElseThrow(() -> new ArtistNotFoundException("Artist with given id does not exist"));

        AlbumEntity albumEntity = null;
        if (body.albumId() != null) {
            albumEntity = albumRepository.findById(body.albumId())
                    .orElseThrow(() -> new AlbumNotFoundException("Album with given title does not exist"));
        }

        SongEntity songToSave = new SongEntity(body.title(), artistEntity, albumEntity);
        SongEntity savedSong = songRepository.save(songToSave);
        return SongMapper.mapEntityToSummary(savedSong);
    }

    @Transactional
    public void update(Long id, SongEditDto body) {
        SongEntity songToUpdate = songRepository.findById(id)
                .orElseThrow(() -> new SongNotFoundException("Song with given id does not exist"));

        songToUpdate.setTitle(body.title());

        ArtistEntity artistEntity = artistRepository.findById(body.artistId())
                .orElseThrow(() -> new ArtistNotFoundException("Artist with given id does not exist"));

        songToUpdate.setArtist(artistEntity);

        if (body.albumId() != null) {
            AlbumEntity albumEntity = albumRepository.findById(body.albumId())
                    .orElseThrow(() -> new AlbumNotFoundException("Album with given id does not exist"));
            songToUpdate.setAlbum(albumEntity);
        } else {
            songToUpdate.setAlbum(null);
        }

        songRepository.save(songToUpdate);
    }

    @Transactional
    public SongSummaryDto assignToAlbum(Long songId, SongAssignToAlbumDto body) {
        SongEntity songEntity = songRepository.findById(songId)
                .orElseThrow(() -> new SongNotFoundException("Song with given id does not exist"));


        AlbumEntity albumEntity = albumRepository.findById(body.albumId())
                .orElseThrow(() -> new AlbumNotFoundException("Album with given id does not exist"));

        if (songEntity.getAlbum() != null && !songEntity.getAlbum().equals(albumEntity)) {
            throw new SongAlreadyAssignedToAlbum("Song with given id already assigned to a different album");
        }
        songEntity.setAlbum(albumEntity);

        return SongMapper.mapEntityToSummary(songEntity);
    }

    @Transactional
    public void delete(Long id) {
        SongEntity songEntity = songRepository.findById(id)
                .orElseThrow(() -> new SongNotFoundException("Song with given id does not exist"));
        songRepository.delete(songEntity);
    }

}

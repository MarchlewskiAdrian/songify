package com.songify.controller;

import com.songify.model.album.view.AlbumSummaryArtistDto;
import com.songify.model.artist.edit.ArtistAddDto;
import com.songify.model.artist.view.ArtistSummaryDto;
import com.songify.model.song.view.SongSummaryArtistDto;
import com.songify.service.ArtistService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Artist")
@RequestMapping("/artists")
@RestController
@AllArgsConstructor
public class ArtistController {
    private final ArtistService artistService;

    @GetMapping
    public List<ArtistSummaryDto> getAll() {
        return artistService.getAll();
    }

    @GetMapping("/{id}")
    public ArtistSummaryDto getById(@PathVariable Long id) {
        return artistService.getById(id);
    }
    @GetMapping("/{id}/songs")
    public List<SongSummaryArtistDto> getSongs(@PathVariable Long id){
        return artistService.getSongs(id);

    }
    @GetMapping("/{id}/albums")
    public List<AlbumSummaryArtistDto> getAlbums(@PathVariable Long id){
        return artistService.getAlbums(id);
    }

    @PostMapping
    public ArtistSummaryDto add(@RequestBody ArtistAddDto body){
        return artistService.add(body);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        artistService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

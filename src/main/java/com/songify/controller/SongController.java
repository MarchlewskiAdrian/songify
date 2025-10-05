package com.songify.controller;

import com.songify.service.SongService;
import com.songify.model.song.edit.SongAddDto;
import com.songify.model.song.edit.SongAssignToAlbumDto;
import com.songify.model.song.edit.SongEditDto;
import com.songify.model.song.view.SongSummaryDto;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@Tag(name = "Song")
@RestController
@RequestMapping("/songs")
@Log4j2
@AllArgsConstructor
class SongController {
    private final SongService songService;

    @GetMapping
    public List<SongSummaryDto> getAll() {
        return songService.getAll();
    }

    @GetMapping("/{id}")
    public SongSummaryDto getById(@PathVariable @Valid Long id) {
        return songService.getById(id);
    }

    @PostMapping
    public ResponseEntity<SongSummaryDto> add(@RequestBody @Valid SongAddDto body) {
        SongSummaryDto songDto = songService.add(body);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(songDto.id())
                .toUri();

        return ResponseEntity.created(uri).body(songDto);
    }

    @PutMapping("/{id}/album")
    public SongSummaryDto assignToAlbum(@PathVariable(name = "id") Long songId,
                                        @Valid @RequestBody SongAssignToAlbumDto body) {
        return songService.assignToAlbum(songId, body);
    }

    @PutMapping("/{id}")
    public SongSummaryDto update(@PathVariable Long id,
                               @Valid @RequestBody SongEditDto body) {
        songService.update(id, body);
        return songService.getById(id);
    }


//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> delete(@PathVariable Long id) {
//        songRepository.findById(id)
//                .orElseThrow(() -> new SongNotFoundException("Song with given id does not exist"));
//
//        songRepository.deleteById(id);
//        return ResponseEntity.noContent().build();
//    }

}

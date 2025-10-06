package com.songify.controller;

import com.songify.service.AlbumService;
import com.songify.model.album.edit.AlbumAddDto;
import com.songify.model.album.view.AlbumDetailsDto;
import com.songify.model.album.view.AlbumFilter;
import com.songify.model.album.view.AlbumSummaryDto;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/albums")
@Tag(name = "Album")
public class AlbumController {
    private final AlbumService albumService;

    @GetMapping
    public List<AlbumSummaryDto> getAll(@RequestParam(required = false) String title,
                                        @RequestParam(required = false) String artistNickname,
                                        @RequestParam(required = false) String genre) {

        AlbumFilter filter = new AlbumFilter(title, artistNickname, genre);
        return albumService.getAll(filter);

    }

    @GetMapping("/{id}")
    public AlbumDetailsDto getById(@PathVariable Long id) {
        return albumService.getById(id);
    }

    @PostMapping
    public AlbumDetailsDto add(@RequestBody AlbumAddDto body) {
        return albumService.add(body);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        albumService.delete(id);
        return ResponseEntity.noContent().build();
    }

}

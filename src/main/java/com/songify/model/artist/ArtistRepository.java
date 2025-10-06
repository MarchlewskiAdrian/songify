package com.songify.model.artist;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ArtistRepository extends CrudRepository<ArtistEntity, Long> {
    @EntityGraph(attributePaths = {"songs", "songs.album"})
    Optional<ArtistEntity> findWithSongsById(Long id);

    @EntityGraph(attributePaths = {"albums"})
    Optional<ArtistEntity> findWithAlbumsById(Long id);
}

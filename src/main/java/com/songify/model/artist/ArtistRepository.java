package com.songify.model.artist;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ArtistRepository extends CrudRepository<ArtistEntity, Long> {
    Optional<ArtistEntity> findByNickname(String nickname);
}

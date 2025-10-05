package com.songify.model.song;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SongRepository extends CrudRepository<SongEntity, Long> {
    List<SongEntity> findByArtist_Id(Long artistId);

}

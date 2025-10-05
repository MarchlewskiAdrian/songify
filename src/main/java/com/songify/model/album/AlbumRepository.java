package com.songify.model.album;

import com.songify.model.album.view.AlbumFilter;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface AlbumRepository extends CrudRepository<AlbumEntity, Long>, JpaSpecificationExecutor<AlbumEntity> {

    List<AlbumEntity> getByArtist_Id(Long artistId);

    default List<AlbumEntity> findByFilter(AlbumFilter filter) {
        Specification<AlbumEntity> spec = Specification.where(null);

        if (filter.title() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("title"), filter.title()));
        }
        if (filter.artistNickname() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("artist").get("nickname"), filter.artistNickname()));
        }
        if (filter.genre() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("genre"), filter.genre()));
        }

        return findAll(spec);
    }


}

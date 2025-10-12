package com.omega.mini_casino.game;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Repository
public interface GameRepository extends JpaRepository<Game, Long> {

    @Query("SELECT g FROM Game g WHERE LOWER(g.name) LIKE LOWER(CONCAT('%', ?1, '%')) OR LOWER(g.description) LIKE LOWER(CONCAT('%', ?1, '%'))")
    List<Game> search(@Param("search") String search);

    Page<Game> findAll(Pageable pageable);

    Page<Game> findByNameContainingIgnoreCase(String search, Pageable pageable);
}

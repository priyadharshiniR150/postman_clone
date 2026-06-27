package com.postmanclone.postmanclone.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.postmanclone.postmanclone.Entity.History;




public interface HistoryRepository extends JpaRepository<History, Long> {
    List<History> findAllByOrderByExecutedAtDesc();

}
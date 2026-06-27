package com.postmanclone.postmanclone.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.postmanclone.postmanclone.Entity.History;
import com.postmanclone.postmanclone.Repository.HistoryRepository;

@Service
public class HistoryService {

    @Autowired
    private HistoryRepository historyRepository;

    public List<History> getAllHistory() {
        return historyRepository.findAllByOrderByExecutedAtDesc();
    }
}
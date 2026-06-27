package com.postmanclone.postmanclone.Controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.postmanclone.postmanclone.Entity.Collections;
import com.postmanclone.postmanclone.Service.CollectionService;

@RestController
@RequestMapping("/api/collections")
public class CollectionController {

    @Autowired
    private CollectionService service;

    @PostMapping
    public Collections createCollection(
            @RequestBody Collections collection) {

        return service.createCollection(collection);
    }

   

    @PutMapping("/{id}")
    public Collections updateCollection(
            @PathVariable Long id,
            @RequestBody Collections collection) {

        return service.updateCollection(id, collection);
    }

    @DeleteMapping("/{id}")
    public String deleteCollection(
            @PathVariable Long id) {

        return service.deleteCollection(id);
    }
}
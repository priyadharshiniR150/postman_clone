package com.postmanclone.postmanclone.Service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.postmanclone.postmanclone.Entity.Collections;
import com.postmanclone.postmanclone.Repository.CollectionsRepository;

@Service
public class CollectionService {

	
	


	    @Autowired
	    private CollectionsRepository repository;

	    public Collections createCollection(
	    		Collections collection) {

	        return repository.save(collection);
	    }

	    

	    public Collections updateCollection(
	            Long id,
	            Collections collection) {

	    	Collections existing = repository.findById(id)
	    	        .orElseThrow(() ->
	    	                new RuntimeException("Collection Id " + id + " Not Found"));
	        existing.setName(collection.getName());
	        

	        return repository.save(existing);
	    }

	    public String deleteCollection(Long id) {

	    	 Collections collection = repository.findById(id)
	    	            .orElseThrow(() ->
	    	                    new RuntimeException("Collection Id " + id + " Not Found"));

	    	    repository.delete(collection);

	        return "Collection Deleted Successfully";
	    }
	}


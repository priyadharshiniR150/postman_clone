package com.postmanclone.postmanclone.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.postmanclone.postmanclone.Entity.Collections;


@Repository
public interface CollectionsRepository extends JpaRepository<Collections, Long> {

	
	
	
	
}

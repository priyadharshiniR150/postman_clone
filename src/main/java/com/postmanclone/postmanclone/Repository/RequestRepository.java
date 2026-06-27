package com.postmanclone.postmanclone.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.postmanclone.postmanclone.Entity.RequestEntity;

public interface RequestRepository  extends JpaRepository<RequestEntity, Long> {

}

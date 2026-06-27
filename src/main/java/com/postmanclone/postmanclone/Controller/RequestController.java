package com.postmanclone.postmanclone.Controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.postmanclone.postmanclone.Entity.RequestEntity;

import com.postmanclone.postmanclone.Service.RequestService;
@RestController
@RequestMapping("/requests")

public class RequestController {
	  @Autowired
	    private RequestService requestService;
	  


	    @PostMapping
	    public RequestEntity create(@RequestBody RequestEntity request) {
	        return requestService.create(request);
	    }

	    @PutMapping("/{id}")
	    public RequestEntity update(@PathVariable Long id,
	                                @RequestBody RequestEntity request) {
	        return requestService.update(id, request);
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Map<String, String>> delete(@PathVariable Long id) {

	        requestService.delete(id);

	        Map<String, String> response = new HashMap<>();
	        response.put("message", "Deleted Successfully");

	        return ResponseEntity.ok(response);
	    }
	    @PostMapping("/{id}/send")
	    public ResponseEntity<String> sendRequest(@PathVariable Long id) {
	        return requestService.execute(id);
	    }
	    @GetMapping("/{id}/code-snippet")
	    public String codeSnippet(@PathVariable Long id) {
	        return requestService.generateCurl(id);
	    }
	   
	    @PostMapping("/import-curl")
	    public RequestEntity importCurl(@RequestBody String curl) {
	        return requestService.importCurl(curl);
	    }
	}





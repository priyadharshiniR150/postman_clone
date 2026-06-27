package com.postmanclone.postmanclone.Service;

import java.time.LocalDateTime;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Arrays;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.postmanclone.postmanclone.Entity.Collections;
import com.postmanclone.postmanclone.Entity.History;
import com.postmanclone.postmanclone.Entity.RequestEntity;
import com.postmanclone.postmanclone.Repository.CollectionsRepository;
import com.postmanclone.postmanclone.Repository.HistoryRepository;
import com.postmanclone.postmanclone.Repository.RequestRepository;

@Service
public class RequestService {

    @Autowired
    private RequestRepository requestRepository;

    @Autowired
    private CollectionsRepository collectionsRepository;

    @Autowired
    private HistoryRepository historyRepository;

    @Autowired
    private RestTemplate restTemplate;

    public RequestEntity create(RequestEntity request) {

        Long collectionId = request.getCollection().getId();

        Collections collection = collectionsRepository
                .findById(collectionId)
                .orElseThrow(() -> new RuntimeException("Collection not found"));

        request.setCollection(collection);

        return requestRepository.save(request);
    }

    public RequestEntity update(Long id, RequestEntity request) {

    	 RequestEntity existing = requestRepository.findById(id)
                 .orElseThrow(() ->
                         new RuntimeException("Request Id " + id + " Not Found"));

        existing.setName(request.getName());
        existing.setUrl(request.getUrl());
        existing.setMethod(request.getMethod());
        existing.setHeaders(request.getHeaders());
        existing.setBody(request.getBody());

        return requestRepository.save(existing);
       
    }

    public String delete(Long id) {

        if (!requestRepository.existsById(id)) {
            throw new RuntimeException("Request Not Found");
        }

        requestRepository.deleteById(id);

        return "Deleted Successfully";
    }

    public ResponseEntity<String> execute(Long id) {

        RequestEntity request = requestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request Not Found"));

        HttpHeaders headers = new HttpHeaders();

        if (request.getHeaders() != null && !request.getHeaders().isEmpty()) {

            Arrays.stream(request.getHeaders().split("\n"))
                    .forEach(header -> {

                        String[] parts = header.split(":", 2);

                        if (parts.length == 2) {
                            headers.add(parts[0].trim(), parts[1].trim());
                        }

                    });
        }

        HttpEntity<String> entity =
                new HttpEntity<>(request.getBody(), headers);

        ResponseEntity<String> response = restTemplate.exchange(
                request.getUrl(),
                HttpMethod.valueOf(request.getMethod().toUpperCase()),
                entity,
                String.class
        );

        History history = new History();
        history.setRequestId(request.getId());
        history.setRequestName(request.getName());
        history.setMethod(request.getMethod());
        history.setUrl(request.getUrl());
        history.setHeaders(request.getHeaders());
        history.setBody(request.getBody());
        history.setExecutedAt(LocalDateTime.now());

        historyRepository.save(history);

        return response;
    }
    public RequestEntity importCurl(String curl) {

        RequestEntity request = new RequestEntity();

        // Method
        if (curl.contains("--request POST")) {
            request.setMethod("POST");
        } else if (curl.contains("--request PUT")) {
            request.setMethod("PUT");
        } else if (curl.contains("--request DELETE")) {
            request.setMethod("DELETE");
        } else {
            request.setMethod("GET");
        }

        // URL
        Pattern urlPattern = Pattern.compile("'(.*?)'");
        Matcher matcher = urlPattern.matcher(curl);

        if (matcher.find()) {
            request.setUrl(matcher.group(1));
        }

        // Headers
        StringBuilder headers = new StringBuilder();

        Pattern headerPattern =
                Pattern.compile("--header\\s+'(.*?)'");

        Matcher headerMatcher =
                headerPattern.matcher(curl);

        while (headerMatcher.find()) {

            headers.append(headerMatcher.group(1))
                   .append("\n");
        }

        request.setHeaders(headers.toString());

        // Body
        Pattern bodyPattern =
                Pattern.compile("--data(?:-raw)?\\s+'([\\s\\S]*?)'");

        Matcher bodyMatcher =
                bodyPattern.matcher(curl);

        if (bodyMatcher.find()) {
            request.setBody(bodyMatcher.group(1));
        }

        return request;
      
    }
    public String generateCurl(Long id) {

        RequestEntity request = requestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request Not Found"));

        StringBuilder curl = new StringBuilder();

        curl.append("curl --location '")
            .append(request.getUrl())
            .append("'");

        if (request.getHeaders() != null && !request.getHeaders().isBlank()) {
            String[] headerList = request.getHeaders().split("\n");

            for (String header : headerList) {
                curl.append(" \\\n--header '")
                    .append(header)
                    .append("'");
            }
        }

        if (request.getBody() != null && !request.getBody().isBlank()) {
            curl.append(" \\\n--data '")
                .append(request.getBody())
                .append("'");
        }

        return curl.toString();
    }
}
package com.mypass.urlshortner.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import com.mypass.urlshortner.models.EncodeRequest;
import com.mypass.urlshortner.models.EncodeResponse;

@RestController
public class EncodeController {
    @PostMapping("/encode")
    public ResponseEntity<EncodeResponse> encode(@RequestBody EncodeRequest encodeRequest) {
        throw new UnsupportedOperationException("Not implemented");
    }
}

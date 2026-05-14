package com.mypass.urlshortner.models;

public class EncodeResponse {
    private String shortUrl;

    public EncodeResponse(String shortUrl) {
        this.shortUrl = shortUrl;
    }

    public String getShortUrl() {
        return shortUrl;
    }

    public void setShortUrl(String shortUrl) {
        this.shortUrl = shortUrl;
    }
}

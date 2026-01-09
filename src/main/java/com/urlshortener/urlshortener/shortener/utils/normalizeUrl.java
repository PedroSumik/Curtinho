package com.urlshortener.urlshortener.shortener.utils;

public class normalizeUrl {
    private final static String HTTP_PREFIX = "http://";
    private final static String HTTPS_PREFIX = "https://";

    public static String normalize(String url) {
        if (!url.startsWith(HTTP_PREFIX) && !url.startsWith(HTTPS_PREFIX)) {
            return HTTPS_PREFIX + url;
        }
        return url;
    }
}


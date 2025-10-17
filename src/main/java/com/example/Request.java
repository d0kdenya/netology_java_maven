package com.example;

import org.apache.http.NameValuePair;
import org.apache.http.client.utils.URLEncodedUtils;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class Request {
    private final String method;
    private final String path;
    private final String version;
    private final Map<String, List<String>> queryParams = new HashMap<>();

    public Request(String method, String fullPath, String version) {
        this.method = method;
        this.version = version;

        // Разделяем путь и query string
        String[] parts = fullPath.split("\\?", 2);
        this.path = parts[0];

        if (parts.length > 1) {
            List<NameValuePair> params = URLEncodedUtils.parse(URI.create("http://localhost?" + parts[1]), StandardCharsets.UTF_8);
            for (NameValuePair pair : params) {
                queryParams.computeIfAbsent(pair.getName(), k -> new ArrayList<>()).add(pair.getValue());
            }
        }
    }

    public String getMethod() {
        return method;
    }

    public String getPath() {
        return path;
    }

    public String getVersion() {
        return version;
    }

    public List<String> getQueryParam(String name) {
        return queryParams.getOrDefault(name, Collections.emptyList());
    }

    public Map<String, List<String>> getQueryParams() {
        return Collections.unmodifiableMap(queryParams);
    }

    @Override
    public String toString() {
        return "Request{" +
                "method='" + method + '\'' +
                ", path='" + path + '\'' +
                ", queryParams=" + queryParams +
                '}';
    }
}

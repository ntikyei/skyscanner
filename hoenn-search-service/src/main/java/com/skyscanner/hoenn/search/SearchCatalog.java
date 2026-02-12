package com.skyscanner.hoenn.search;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.skyscanner.hoenn.model.SearchResult;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;

public class SearchCatalog {
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
    private static final TypeReference<List<SearchResult>> SEARCH_RESULTS_TYPE = new TypeReference<>() {
    };

    private final List<SearchResult> searchResults;

    public SearchCatalog(List<SearchResult> searchResults) {
        this.searchResults = List.copyOf(searchResults);
    }

    public static SearchCatalog fromSources(String hotelsSource, String rentalCarsSource) {
        List<SearchResult> hotels = loadSearchResults(hotelsSource);
        List<SearchResult> rentalCars = loadSearchResults(rentalCarsSource);

        List<SearchResult> merged = Stream.concat(hotels.stream(), rentalCars.stream()).toList();
        return new SearchCatalog(merged);
    }

    public List<SearchResult> searchByCity(String city) {
        String normalizedCity = normalize(city);
        List<SearchResult> filteredResults = new ArrayList<>();

        for (SearchResult searchResult : searchResults) {
            if (normalize(searchResult.getCity()).equals(normalizedCity)) {
                filteredResults.add(searchResult);
            }
        }
        return filteredResults;
    }

    public int resultCount() {
        return searchResults.size();
    }

    private static String normalize(String value) {
        return value == null ? "" : value.trim().toLowerCase(Locale.ROOT);
    }

    private static List<SearchResult> loadSearchResults(String source) {
        try {
            if (source.startsWith("classpath:")) {
                String classpathLocation = source.substring("classpath:".length());
                InputStream stream = SearchCatalog.class.getClassLoader().getResourceAsStream(classpathLocation);
                if (stream == null) {
                    throw new IllegalStateException("Classpath resource not found: " + classpathLocation);
                }
                try (InputStream inputStream = stream) {
                    return OBJECT_MAPPER.readValue(inputStream, SEARCH_RESULTS_TYPE);
                }
            }
            return OBJECT_MAPPER.readValue(Files.readString(Path.of(source)), SEARCH_RESULTS_TYPE);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load search results from source: " + source, e);
        }
    }
}

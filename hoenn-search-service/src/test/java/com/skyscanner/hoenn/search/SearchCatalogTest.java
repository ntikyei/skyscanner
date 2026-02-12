package com.skyscanner.hoenn.search;

import com.skyscanner.hoenn.model.SearchResult;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SearchCatalogTest {

    @Test
    void searchByCityMatchesResultsCaseInsensitive() {
        SearchCatalog catalog = SearchCatalog.fromSources(
                "classpath:test-data/test-hotels.json",
                "classpath:test-data/test-rental-cars.json"
        );

        List<SearchResult> response = catalog.searchByCity(" slateport ");

        assertEquals(4, response.size());
        assertEquals("Coral Stay", response.get(0).getTitle());
        assertEquals("rental_car", response.get(3).getKind());
    }

    @Test
    void searchByCityReturnsEmptyListWhenNoMatches() {
        SearchCatalog catalog = SearchCatalog.fromSources(
                "classpath:test-data/test-hotels.json",
                "classpath:test-data/test-rental-cars.json"
        );

        List<SearchResult> response = catalog.searchByCity("Ever Grande");

        assertEquals(0, response.size());
    }
}

package com.skyscanner.hoenn.web;

import com.skyscanner.hoenn.model.Search;
import com.skyscanner.hoenn.model.SearchResult;
import com.skyscanner.hoenn.search.SearchCatalog;
import jakarta.ws.rs.BadRequestException;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SearchResourceTest {

    private static final SearchCatalog CATALOG = new SearchCatalog(
            List.of(
                    new SearchResult("mauville", "hotel", "Skyline Hotel"),
                    new SearchResult("mauville", "rental_car", "Volt Cars")
            )
    );

    private static final SearchResource RESOURCE = new SearchResource(CATALOG);

    @Test
    void searchReturnsMatches() {
        List<SearchResult> response = RESOURCE.search(new Search("Mauville"));

        assertEquals(2, response.size());
        assertEquals("hotel", response.get(0).getKind());
    }

    @Test
    void searchReturnsBadRequestWhenCityMissing() {
        assertThrows(BadRequestException.class, () -> RESOURCE.search(new Search("  ")));
    }
}

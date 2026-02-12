package com.skyscanner.hoenn.web;

import com.skyscanner.hoenn.model.Search;
import com.skyscanner.hoenn.model.SearchResult;
import com.skyscanner.hoenn.search.SearchCatalog;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/search")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class SearchResource {
    private final SearchCatalog catalog;

    public SearchResource(SearchCatalog catalog) {
        this.catalog = catalog;
    }

    @POST
    public List<SearchResult> search(Search search) {
        if (search == null || search.getCity() == null || search.getCity().trim().isEmpty()) {
            throw new BadRequestException("Request body must contain a non-empty 'city' field.");
        }
        return catalog.searchByCity(search.getCity());
    }
}

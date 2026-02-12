package com.skyscanner.hoenn.health;

import com.codahale.metrics.health.HealthCheck;
import com.skyscanner.hoenn.search.SearchCatalog;

public class SearchHealthCheck extends HealthCheck {
    private final SearchCatalog catalog;

    public SearchHealthCheck(SearchCatalog catalog) {
        this.catalog = catalog;
    }

    @Override
    protected Result check() {
        if (catalog.resultCount() == 0) {
            return Result.unhealthy("Catalog is empty.");
        }
        return Result.healthy("Search results loaded: %d".formatted(catalog.resultCount()));
    }
}

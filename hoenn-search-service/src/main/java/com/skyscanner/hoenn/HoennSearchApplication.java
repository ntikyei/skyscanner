package com.skyscanner.hoenn;

import com.skyscanner.hoenn.health.SearchHealthCheck;
import com.skyscanner.hoenn.search.SearchCatalog;
import com.skyscanner.hoenn.web.SearchResource;
import io.dropwizard.core.Application;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;

public class HoennSearchApplication extends Application<HoennSearchConfiguration> {

    public static void main(String[] args) throws Exception {
        new HoennSearchApplication().run(args);
    }

    @Override
    public String getName() {
        return "hoenn-search-service";
    }

    @Override
    public void initialize(Bootstrap<HoennSearchConfiguration> bootstrap) {
        // No custom bootstrap behavior required.
    }

    @Override
    public void run(HoennSearchConfiguration configuration, Environment environment) {
        SearchCatalog catalog = SearchCatalog.fromSources(
                configuration.getHotelsSource(),
                configuration.getRentalCarsSource()
        );

        environment.jersey().register(new SearchResource(catalog));
        environment.healthChecks().register("search-catalog", new SearchHealthCheck(catalog));
    }
}

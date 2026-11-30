package com.epam.training.student_arkadii_ilinov.data;

import static com.epam.training.student_arkadii_ilinov.config.TestDataReader.readProperty;

public final class ProductFilterFactory {
    private ProductFilterFactory() {
    }

    public static ProductFilter createFilter() {
        return new ProductFilter(
                readProperty("filter.sort"),
                Integer.parseInt(readProperty("filter.maxPrice")),
                readProperty("filter.category")
        );
    }
}

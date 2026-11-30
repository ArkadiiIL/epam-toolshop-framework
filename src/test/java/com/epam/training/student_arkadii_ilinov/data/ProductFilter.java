package com.epam.training.student_arkadii_ilinov.data;

public record ProductFilter(
        String sortOption,
        int maxPrice,
        String category
) {
}

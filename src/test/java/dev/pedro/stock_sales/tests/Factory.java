package dev.pedro.stock_sales.tests;

import dev.pedro.stock_sales.domain.Category;
import dev.pedro.stock_sales.dto.CategoryRequest;
import dev.pedro.stock_sales.dto.CategoryResponse;

public class Factory {

    public static Category createCategoryIdNull() {
        Category category = new Category(null, "Fruits");
        return category;
    }

    public static Category createCategory() {
        Category category = new Category(1L, "Fruits");
        return category;
    }

    public static CategoryRequest createCategoryRequest() {
        CategoryRequest req = new CategoryRequest("Fruits");
        return req;
    }

    public static CategoryRequest createCategoryRequestOther() {
        CategoryRequest req = new CategoryRequest("Vegetables");
        return req;
    }

    public static CategoryResponse createCategoryResponse() {
        CategoryResponse dto = new CategoryResponse(1L, "Fruits");
        return dto;
    }
}

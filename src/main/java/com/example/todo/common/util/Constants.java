package com.example.todo.common.util;

public final class Constants {

    // Prevent instantiation of this utility class
    private Constants() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    // API Route Base Paths
    public static final String API_BASE_URL = "/api/v1";
    public static final String AUTH_BASE_URL = "/api/auth";

    // Validation Message Constants
    public static final String INVALID_EMAIL_MSG = "Invalid email format or domain provided";
    public static final String INVALID_UUID_MSG = "Invalid UUID format";
    
    // Pagination & Sorting Defaults
    public static final String DEFAULT_PAGE_NUMBER = "0";
    public static final String DEFAULT_PAGE_SIZE = "10";
    public static final String DEFAULT_SORT_BY = "id";
    public static final String DEFAULT_SORT_DIRECTION = "asc";
}

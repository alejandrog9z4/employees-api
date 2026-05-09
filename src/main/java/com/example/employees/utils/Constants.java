package com.example.employees.utils;

public class Constants {
    private Constants() {}

    public static final String BASE_PATH = "/employees";
    public static final String ID_PATH = "/{id}";

    public static final String HTTP_200 = "200";
    public static final String HTTP_201 = "201";
    public static final String HTTP_204 = "204";
    public static final String HTTP_400 = "400";
    public static final String HTTP_404 = "404";
    public static final String HTTP_500 = "500";

    public static final String DESC_LIST_ALL = "List all employees";
    public static final String DESC_FIND_BY_ID = "Find employee by id";
    public static final String DESC_CREATE = "Create employees";
    public static final String DESC_UPDATE = "Employee updated";
    public static final String DESC_DELETE = "Employee deleted";
    public static final String DESC_BAD_REQUEST = "Invalid request payload";
    public static final String DESC_NOT_FOUND = "Employee id not found";
    public static final String DESC_INTERNAL_ERROR = "Internal server error";
}

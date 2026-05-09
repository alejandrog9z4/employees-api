package com.example.employees.exception;

public class EmployeeCustomsExceptions extends RuntimeException{
    public EmployeeCustomsExceptions(Integer id){super("Employee not found with id: "+id);}
    public EmployeeCustomsExceptions(String message){super(message);}
}

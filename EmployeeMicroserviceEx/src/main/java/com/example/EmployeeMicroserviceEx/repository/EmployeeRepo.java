package com.example.EmployeeMicroserviceEx.repository;

import  org.springframework.data.jpa.repository.JpaRepository;

import com.example.EmployeeMicroserviceEx.model.Employee; 
public  interface  EmployeeRepo  extends  JpaRepository<Employee, Integer> { 
} 
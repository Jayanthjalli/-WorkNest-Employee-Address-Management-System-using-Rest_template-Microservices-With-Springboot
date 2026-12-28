
package com.example.EmployeeMicroserviceEx.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.EmployeeMicroserviceEx.model.Employee;
import com.example.EmployeeMicroserviceEx.repository.EmployeeRepo;
import com.example.EmployeeMicroserviceEx.response.AddressResponse;
import com.example.EmployeeMicroserviceEx.response.EmployeeResponse;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    @Autowired
    private ModelMapper mapper;

    @Autowired
    private RestTemplate restTemplate;

    public EmployeeResponse getEmployeeById(int id) {

        // Fetch employee from database
        Optional<Employee> employee = employeeRepo.findById(id);

        // Check whether employee exists
        if (employee.isEmpty()) {
            throw new RuntimeException("Employee not found with ID: " + id);
        }

        // Convert Employee entity into EmployeeResponse DTO
        EmployeeResponse employeeResponse =
                mapper.map(employee.get(), EmployeeResponse.class);

        // Call Address Microservice
        AddressResponse addressResponse =
                restTemplate.getForObject(
                    "http://localhost:8182/address-service/address/{id}",
                    AddressResponse.class,
                    id
                );

        // Set address response
        employeeResponse.setAddressResponse(addressResponse);

        return employeeResponse;
    }
}

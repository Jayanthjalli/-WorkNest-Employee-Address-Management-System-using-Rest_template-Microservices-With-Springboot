package com.example.AddressMicroserviceEx.repository;

import  java.util.Optional;

import  org.springframework.data.jpa.repository.JpaRepository;
import  org.springframework.data.jpa.repository.Query;
import  org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.AddressMicroserviceEx.model.Address; 
@Repository 
public  interface  AddressRepo  extends  JpaRepository<Address, Integer> { 
@Query  ( 
nativeQuery =  true  , 
value 
=  "SELECT ea.id, ea.city, ea.state FROM address ea join employee2 e on e.id = ea.id where ea.id=e.id"  ) 
Optional<Address> findAddressByEmployeeId(  @Param  (  "employeeId"  )  int 
employeeId); 
} 

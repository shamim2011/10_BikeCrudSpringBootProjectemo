package com.example.BikeCrud.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BikeCrud.entity.Bike;

public interface BikeRepository extends JpaRepository<Bike,String>{

}

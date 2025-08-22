package com.example.BikeCrud.services;

import java.util.List;

import com.example.BikeCrud.entity.Bike;

public interface BikeService {
	public String createBike(Bike b);
	
	public List<Bike> fetchBike();
	
	public String updateBike(Bike b);
	
	public String deleteBike(String engNo);
}

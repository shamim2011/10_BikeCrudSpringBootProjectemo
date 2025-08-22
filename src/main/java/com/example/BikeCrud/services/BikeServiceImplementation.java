package com.example.BikeCrud.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.BikeCrud.entity.Bike;
import com.example.BikeCrud.repository.BikeRepository;

@Service
public class BikeServiceImplementation implements BikeService{
	BikeRepository bkrepo;
	
	
	
	public BikeServiceImplementation(BikeRepository bkrepo) {
		super();
		this.bkrepo = bkrepo;
	}

	@Override
	public String createBike(Bike b) {
		bkrepo.save(b);
		return "Bike object is created and saved";
	}

	@Override
	public List<Bike> fetchBike() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String updateBike(Bike b) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String deleteBike(String engNo) {
		// TODO Auto-generated method stub
		return null;
	}

}

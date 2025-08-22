package com.example.BikeCrud.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.BikeCrud.entity.Bike;
import com.example.BikeCrud.services.BikeService;

@RestController
@RequestMapping("bike")
public class BikeController {
	
	BikeService bkserve;

	public BikeController(BikeService bkserve) {
		super();
		this.bkserve = bkserve;
	}
	
	
	@PostMapping
	public String createBike(@RequestBody Bike b) {
		String msg = bkserve.createBike(b);
		return msg;
	}
	

}

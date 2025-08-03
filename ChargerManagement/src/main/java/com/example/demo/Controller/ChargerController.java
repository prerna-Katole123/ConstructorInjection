package com.example.demo.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Charger;
import com.example.demo.Service.ChargerService;

@RestController
public class ChargerController {
	
	private ChargerService cs;
	public ChargerController(ChargerService cs)
	{
		this .cs=cs;
	}
	
	@PostMapping("charger")
	public String get(@RequestBody Charger c)
	{
		cs.chargerRepaired();
		return "your charger is repaired so you can take it from our shop";
	}

}

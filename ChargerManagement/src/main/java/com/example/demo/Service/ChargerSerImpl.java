package com.example.demo.Service;

import org.springframework.stereotype.Service;

@Service
public class ChargerSerImpl implements ChargerService {

	@Override
	public void chargerRepaired() {
		System.out.println("your charger is repaired");
	}

}

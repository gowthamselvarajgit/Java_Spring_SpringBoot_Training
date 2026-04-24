package org.gowtham.hibernate_recap.service;

import org.gowtham.hibernate_recap.model.Laptop;
import org.gowtham.hibernate_recap.repository.LaptopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LaptopService {

    @Autowired
    LaptopRepository laptopRepository;

    public void addLaptop(Laptop laptop){
        laptopRepository.save(laptop);
    }
}

package com.sms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sms.dao.CoffeeDAO;
import com.sms.model.Coffee;

@Service
public class CoffeeServiceImpl implements CoffeeService {

    @Autowired
    private CoffeeDAO coffeeDAO;

    @Override
    public void saveCoffee(Coffee coffee) {
        coffeeDAO.saveCoffee(coffee);
    }

    @Override
    public List<Coffee> getAllCoffee() {
        return coffeeDAO.getAllCoffee();
    }

    @Override
    public void deleteCoffee(int id) {
        coffeeDAO.deleteCoffee(id);
    }
}
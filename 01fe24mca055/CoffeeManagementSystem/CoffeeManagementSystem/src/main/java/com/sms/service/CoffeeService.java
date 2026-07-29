package com.sms.service;

import java.util.List;
import com.sms.model.Coffee;

public interface CoffeeService {

    void saveCoffee(Coffee coffee);

    List<Coffee> getAllCoffee();

    void deleteCoffee(int id);
}
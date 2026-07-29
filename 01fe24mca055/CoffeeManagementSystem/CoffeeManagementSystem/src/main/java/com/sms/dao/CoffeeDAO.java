package com.sms.dao;

import java.util.List;
import com.sms.model.Coffee;

public interface CoffeeDAO {

    void saveCoffee(Coffee coffee);

    List<Coffee> getAllCoffee();

    void deleteCoffee(int id);
}
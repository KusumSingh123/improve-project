package com.taskThree.TaskThree.service.implementation;

import com.taskThree.TaskThree.entity.City;
import com.taskThree.TaskThree.repository.CityRepository;
import com.taskThree.TaskThree.service.CityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class CityServiceImpl implements CityService {

    @Autowired
    private CityRepository cityRepo;

    @Override
    public List<String> findAllCityId(String cityName) {
        List<City> cityList = cityRepo.findAll();
        List<City> cityListTwo = cityRepo.findAllByCityName(cityName);
        List<String> cityId = new ArrayList<>();
        for(City city : cityList){
            if (city.getCityName().equalsIgnoreCase(cityName)){
                cityId.add(city.getCityNumber());
            }
        }
        return cityId;
    }
}

package com.taskThree.TaskThree.service;

import com.taskThree.TaskThree.entity.City;

import java.util.List;

public interface CityService {
    List<String> findAllCityId(String cityName);
}

package com.taskThree.TaskThree.service;

import com.taskThree.TaskThree.dto.PancardResponseDto;
import com.taskThree.TaskThree.dto.PersonRequestDto;
import com.taskThree.TaskThree.dto.PersonResponseDto;

import java.util.List;

public interface PersonService {
    PersonResponseDto savePersons(PersonRequestDto dto);

    List<PersonResponseDto> FindAllPersonsNotHavingPanCard();

    List<PersonResponseDto> findAllPersonsBelongsToTheCity(String cityName);

    List<PersonResponseDto> findAllHavingSameName(String name);

    String countByGender();

}

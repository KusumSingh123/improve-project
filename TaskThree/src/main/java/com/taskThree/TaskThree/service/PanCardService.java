package com.taskThree.TaskThree.service;

import com.taskThree.TaskThree.dto.PancardResponseDto;
import com.taskThree.TaskThree.entity.PanCard;

import java.util.List;

public interface PanCardService {

    Long countOfPanCardHavingAgeLessThan25(int age);

    List<PancardResponseDto> getAllPanCardWhoseAgeIsUnder25(int age);

    List<PancardResponseDto> findAllPanStartsWith(String prefix);

}

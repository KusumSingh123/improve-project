package com.taskThree.TaskThree.service.implementation;

import com.taskThree.TaskThree.dto.PancardResponseDto;
import com.taskThree.TaskThree.dto.PersonResponseDto;
import com.taskThree.TaskThree.entity.PanCard;
import com.taskThree.TaskThree.repository.PanCardRepository;
import com.taskThree.TaskThree.service.PanCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class PanCardServiceImplementation implements PanCardService {

    @Autowired
    private PanCardRepository panCardRepo;

    @Override
    public Long countOfPanCardHavingAgeLessThan25(int age) {

        return panCardRepo.countByAgeLessThan(age);
    }

    @Override
    public List<PancardResponseDto> getAllPanCardWhoseAgeIsUnder25(int age) {
        List<PanCard> panCardList = panCardRepo.findAllByAgeLessThan(age);
        List<PancardResponseDto> responseDtoList = new ArrayList<>();

        for(PanCard panCard : panCardList){
            responseDtoList.add(panCardEntityToResponseDto(panCard));
        }
        return responseDtoList;
    }

    @Override
    public List<PancardResponseDto> findAllPanStartsWith(String prefix) {
        List<PanCard> panCardList = panCardRepo.findAllByPanNumberContains(prefix.toUpperCase());
        List<PancardResponseDto> responseDtoList = new ArrayList<>();
        for(PanCard panCard : panCardList){
            responseDtoList.add(panCardEntityToResponseDto(panCard));
        }
        return responseDtoList;
    }

    public PancardResponseDto panCardEntityToResponseDto(PanCard panCard){
        PancardResponseDto responseDto = new PancardResponseDto();
        responseDto.setPanNumber(panCard.getPanNumber());
        responseDto.setPanName(panCard.getPanName());
        responseDto.setAge(panCard.getAge());
        return responseDto;
    }
}

package com.taskThree.TaskThree.controller;

import com.taskThree.TaskThree.dto.PancardResponseDto;
import com.taskThree.TaskThree.dto.PersonRequestDto;
import com.taskThree.TaskThree.dto.PersonResponseDto;
import com.taskThree.TaskThree.service.PanCardService;
import com.taskThree.TaskThree.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PersonController {

    @Autowired
    private PersonService personService;

    @Autowired
    private PanCardService panService;

    @PostMapping("/save-persons")
    public PersonResponseDto savePersons(@RequestBody PersonRequestDto dto){
        return personService.savePersons(dto);
    }

    @GetMapping("/get-all-having-no-pan")
    public List<PersonResponseDto> FindAllPersonsNotHavingPanCard(){
        return personService.FindAllPersonsNotHavingPanCard();
    }

    @GetMapping("/count-by-age-less-than/{age}")
    public Long countPancard(@PathVariable int age){
        return panService.countOfPanCardHavingAgeLessThan25(age);
    }

    @GetMapping("get-all-pan-under-age/{age}")
    public List<PancardResponseDto> getAllPanUnderAge25(@PathVariable int age){
        return panService.getAllPanCardWhoseAgeIsUnder25(age);
    }

    @GetMapping("/get-all-person-belongs-to-that-city/{cityName}")
    public List<PersonResponseDto> findAllBelongsToParticularCity(@PathVariable String cityName){
        return personService.findAllPersonsBelongsToTheCity(cityName);
    }

    @GetMapping("find-by-same-name/{name}")
    public List<PersonResponseDto> findAllBySameName(@PathVariable String name){
        return personService.findAllHavingSameName(name);
    }

    @GetMapping("find-pan-by-id-contains/{prefix}")
    public List<PancardResponseDto> findPanByNumberContains(@PathVariable String prefix){
        return panService.findAllPanStartsWith(prefix);
    }

    @GetMapping("/count-by-gender")
    public String countByGender(){
        return personService.countByGender();
    }

    p{
        color:"white";
    }
}


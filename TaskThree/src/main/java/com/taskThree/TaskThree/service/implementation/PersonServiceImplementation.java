package com.taskThree.TaskThree.service.implementation;

import com.taskThree.TaskThree.dto.PancardResponseDto;
import com.taskThree.TaskThree.dto.PersonRequestDto;
import com.taskThree.TaskThree.dto.PersonResponseDto;
import com.taskThree.TaskThree.entity.City;
import com.taskThree.TaskThree.entity.PanCard;
import com.taskThree.TaskThree.entity.Person;
import com.taskThree.TaskThree.repository.CityRepository;
import com.taskThree.TaskThree.repository.PanCardRepository;
import com.taskThree.TaskThree.repository.PersonRepository;
import com.taskThree.TaskThree.service.CityService;
import com.taskThree.TaskThree.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PersonServiceImplementation implements PersonService {

    @Autowired
    private PersonRepository personRepo;

    @Autowired
    private PanCardRepository panCardRepo;

    @Autowired
    private CityRepository cityRepo;

    @Autowired
    private CityService cityService;

    @Override
    public PersonResponseDto savePersons(PersonRequestDto dto) {

        Person person = new Person();

        person.setName(dto.getName());
        person.setAddress(dto.getAddress());
        person.setGender(dto.getGender());

        if(dto.getPanDto()!= null){
            PanCard panCard = new PanCard();
            panCard.setPanName(dto.getName());
            panCard.setAge(dto.getPanDto().getAge());
            person.setPanCard(panCard);
        }


        City city = new City();

        city.setCityName(dto.getCityName());

        person.setCity(city);

       // panCard.setPerson(person);

        Person person1 = personRepo.save(person);
        return personEntityToResponseDto(person1);
    }

    @Override
    public List<PersonResponseDto> findAllPersonsBelongsToTheCity(String cityName) {

       List<String> cityId = cityService.findAllCityId(cityName);

       List<PersonResponseDto> responseDtoList = new ArrayList<>();

        List<Person> personList = personRepo.findAll();

       for (String id : cityId){
           for (Person person : personList) {
               if(person.getCity().getCityNumber().equals(id))
                   responseDtoList.add(personEntityToResponseDto(person));
           }
       }
       return responseDtoList;
    }

    @Override
    public List<PersonResponseDto> findAllHavingSameName(String name) {
        List<Person> personList = personRepo.findAllByNameLike(name);
        List<PersonResponseDto> responseDtoList = new ArrayList<>();
        for (Person person : personList){
            responseDtoList.add(personEntityToResponseDto(person));
        }
        return responseDtoList;
    }

    @Override
    public String countByGender() {
        int countMale = 0,countFemale = 0;
        List<Person> personList = personRepo.findAll();

        for(Person person : personList){
            if(person.getGender().equalsIgnoreCase("Male"))
                countMale++;
            else if (person.getGender().equalsIgnoreCase("Female")) {
                countFemale++;
            }
        }
        return "Male Persons = "+countMale +" "+"And Female = "+countFemale;
    }


    @Override
    public List<PersonResponseDto> FindAllPersonsNotHavingPanCard() {

        List<Person> personList = personRepo.findAll();

        List<PersonResponseDto> responseDtoList = new ArrayList<>();
        for (Person person : personList){
            if(person.getPanCard().getPanName()==null)
                responseDtoList.add(personEntityToResponseDto(person));
        }
        return responseDtoList;
    }

    public PersonResponseDto personEntityToResponseDto(Person person){
        PersonResponseDto responseDto = new PersonResponseDto();
        responseDto.setPersonId(person.getId());
        responseDto.setName(person.getName());
        responseDto.setAge(person.getPanCard().getAge());
        responseDto.setGender(person.getGender());
        responseDto.setAddress(person.getAddress());
        responseDto.setCityNumber(person.getCity().getCityNumber());
        responseDto.setCityName(person.getCity().getCityName());
        responseDto.setPanNumber(person.getPanCard().getPanNumber());
        return responseDto;
    }
}

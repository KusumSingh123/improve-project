package com.taskThree.TaskThree.repository;

import com.taskThree.TaskThree.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PersonRepository extends JpaRepository<Person,String> {

    //List<Person> findAllBy(String id);



    //List<Person> findAllByCityNumber(String cityId);

    List<Person> findAllByNameLike(String name);


}

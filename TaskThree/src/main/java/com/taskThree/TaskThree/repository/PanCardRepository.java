package com.taskThree.TaskThree.repository;

import com.taskThree.TaskThree.entity.PanCard;
import com.taskThree.TaskThree.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PanCardRepository extends JpaRepository<PanCard,String> {

    Long countByAgeLessThan(int age);

    List<PanCard> findAllByAgeLessThan(int age);

    List<PanCard> findAllByPanNumberContains(String prefix);

    //List<PanCard> findAllByPanNumberIsNull(String panNumber);
}

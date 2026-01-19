package com.taskThree.TaskThree.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class City {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String cityNumber;
    private String cityName;
    @OneToMany(cascade = CascadeType.ALL)
    private List<Person> personList;
}

package com.taskThree.TaskThree.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;
    private String address;
    private String gender;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "PAN_NO")
    private PanCard panCard;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "City_id")
    private City city;
}

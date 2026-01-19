package com.taskThree.TaskThree.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.context.annotation.Primary;

import java.time.LocalDate;

@Entity
@Getter
@Setter
public class PanCard {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String panNumber;

    private String panName;

    private int age;

    @OneToOne(mappedBy = "panCard")
    private Person person;
}

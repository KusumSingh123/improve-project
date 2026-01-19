package com.taskThree.TaskThree.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PersonRequestDto {

    private String name;
    private String address;
    private String gender;
    private PancardRequestDto panDto;
    private String cityName;
}

package tn.esprit.workify.DTO;


import lombok.Data;
import tn.esprit.workify.entities.pack.Dur;
import tn.esprit.workify.entities.pack.UserType;

import java.util.List;

@Data
public class CreatePackDto {
    private String name;
    private String description;
    private Float price;
    private Dur duration;
    private UserType userType;
    private List<String> features;
}

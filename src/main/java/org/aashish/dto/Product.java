package org.aashish.dto;

import lombok.Data;

@Data
public class Product {
    private int id;
    private String name;
    private boolean isAvailable;

    //Will have more fields in it, as this is just  LLD as per interview Prep
}

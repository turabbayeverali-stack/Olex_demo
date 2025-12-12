package org.example.entity;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(callSuper = true)
public class Adres {
    private String city;
    private String street;
    private int  apartmentNumber;

}

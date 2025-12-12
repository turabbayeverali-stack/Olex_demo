package org.example.entity;

import lombok.*;
import org.example.enums.HomeType;
import org.example.enums.PostType;

import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString(exclude = {"id"})
public class PostEntity implements Serializable {
    private String id;
    private HomeType homeType;
    private Adres adres;
    private double field;
    private int roomCount;
    private Long price;
    private PostType postType;
    private String description;
    private String userId;
}

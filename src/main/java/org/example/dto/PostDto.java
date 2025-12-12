package org.example.dto;

import org.example.entity.Adres;
import org.example.enums.HomeType;
import org.example.enums.PostType;

public record PostDto(
         HomeType homeType,
         AdresDto adres,
         double field,
         int roomCount,
         Long price,
         PostType postType,
         String description) {
}

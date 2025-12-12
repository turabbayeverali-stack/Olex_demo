package org.example.dto;

import org.example.enums.HomeType;
import org.example.enums.PostType;

public record FilterDto(
        HomeType homeType,
        String addres,
        int romCount,
        double filed,
        long price,
        PostType postype
) {
}

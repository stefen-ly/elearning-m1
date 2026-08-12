package org.example.eleraninga001m1.feature.auth.dto;

import lombok.Getter;

@Getter
public enum GenderOption {
    FEMALE("Female"),
    MALE("Male"),
    OTHER("Other");

    private final String genderOption ;
    GenderOption(String genderOption) {
        this.genderOption = genderOption;
    }
}

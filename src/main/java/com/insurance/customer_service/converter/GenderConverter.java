package com.insurance.customer_service.converter;

import com.insurance.customer_service.enums.Gender;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class GenderConverter implements AttributeConverter<Gender, String> {

    @Override
    public String convertToDatabaseColumn(Gender gender) {
        if (gender == null) {
            return null;
        }
        return gender.name(); // Store as 'MALE' or 'FEMALE'
    }

    @Override
    public Gender convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.trim().isEmpty()) {
            return null;
        }

        // Handle case-insensitive and short forms
        String normalized = dbData.trim().toUpperCase();

        switch (normalized) {
            case "M":
            case "MALE":
                return Gender.MALE;
            case "F":
            case "FEMALE":
                return Gender.FEMALE;
            default:
                throw new IllegalArgumentException("Unknown gender value: " + dbData);
        }
    }
}

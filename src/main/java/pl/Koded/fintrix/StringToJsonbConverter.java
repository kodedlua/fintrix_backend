package pl.Koded.fintrix;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class StringToJsonbConverter implements AttributeConverter<String, String> {
    @Override
    public String convertToDatabaseColumn(String attribute) {
        if (attribute == null) return null;
        return attribute; // Hibernate will use the columnDefinition = "jsonb"
    }

    @Override
    public String convertToEntityAttribute(String dbData) {
        return dbData;
    }
}

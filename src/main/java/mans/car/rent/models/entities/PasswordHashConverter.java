package mans.car.rent.models.entities;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Converter
public class PasswordHashConverter implements AttributeConverter<String, String> {

    private static final PasswordEncoder ENCODER = new BCryptPasswordEncoder();

    @Override
    public String convertToDatabaseColumn(String raw) {
        if (raw == null) return null;
        return ENCODER.encode(raw);
    }

    @Override
    public String convertToEntityAttribute(String dbData) {
        return dbData; // nie dekodujemy
    }
}

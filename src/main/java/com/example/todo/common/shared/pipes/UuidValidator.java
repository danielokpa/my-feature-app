package com.example.todo.common.shared.pipes;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.regex.Pattern;

import com.example.todo.common.shared.interfaces.ValidUuid;

public class UuidValidator implements ConstraintValidator<ValidUuid, String> {
    
    // Exact match for the UUID v4 regex from your NestJS script
    private static final Pattern UUID_V4_REGEX = Pattern.compile(
        "^[0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}$", 
        Pattern.CASE_INSENSITIVE
    );

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return false;
        }
        return UUID_V4_REGEX.matcher(value).matches();
    }
}

package org.example;

import java.util.regex.Pattern;

public class NameValidator {

    private static final String NAME_REGEX =
            "^[\\p{L} .'-]{2,50}$";

    private static final Pattern NAME_PATTERN =
            Pattern.compile(NAME_REGEX);

    public static boolean isValidPersonName(String name) {

        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        return NAME_PATTERN.matcher(name.trim()).matches();
    }
}

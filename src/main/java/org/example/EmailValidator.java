
package org.example;

import java.util.regex.Pattern;

public class EmailValidator {

    private static final String EMAIL_REGEX =
            "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";

    private static final Pattern PATTERN =
            Pattern.compile(EMAIL_REGEX);

    public static boolean isValid(String email) {

        return email != null &&
                PATTERN.matcher(email.trim()).matches();
    }
}

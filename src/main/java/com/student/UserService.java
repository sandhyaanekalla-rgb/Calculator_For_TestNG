
package com.student;

import java.util.HashSet;
import java.util.Set;

public class UserService {

    private final Set<String> registeredEmails = new HashSet<>();

    public boolean register(String name, String email) {

        if (name == null || name.trim().length() < 4) {
            return false;
        }

        if (email == null ||
                !email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            return false;
        }

        return registeredEmails.add(email.toLowerCase());
    }

    public boolean isRegistered(String email) {

        return email != null &&
                registeredEmails.contains(email.toLowerCase());
    }
}

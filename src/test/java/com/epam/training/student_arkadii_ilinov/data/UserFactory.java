package com.epam.training.student_arkadii_ilinov.data;

import com.epam.training.student_arkadii_ilinov.util.RandomGeneratorUtil;

import java.time.LocalDate;

import static com.epam.training.student_arkadii_ilinov.config.TestDataReader.readProperty;

public final class UserFactory {
    private UserFactory() {
    }

    public static User createNewUser() {
        return new User(
                readProperty("user.firstName"),
                readProperty("user.lastName"),
                getDateOfBirth(),
                readProperty("user.country"),
                readProperty("user.postalCode"),
                readProperty("user.houseNumber"),
                readProperty("user.phone"),
                RandomGeneratorUtil.generateEmail(),
                RandomGeneratorUtil.generatePassword()
        );
    }

    private static LocalDate getDateOfBirth() {
        return LocalDate.parse(readProperty("user.dateOfBirth"));
    }
}

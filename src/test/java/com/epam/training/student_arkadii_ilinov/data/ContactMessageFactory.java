package com.epam.training.student_arkadii_ilinov.data;

import static com.epam.training.student_arkadii_ilinov.config.TestDataReader.readProperty;

public final class ContactMessageFactory {
    private ContactMessageFactory() {
    }

    public static ContactMessage createNewMessage() {
        return new ContactMessage(
                readProperty("contact.subject"),
                readProperty("contact.message")
        );
    }
}

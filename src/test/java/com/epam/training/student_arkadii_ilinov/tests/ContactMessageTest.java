package com.epam.training.student_arkadii_ilinov.tests;

import com.epam.training.student_arkadii_ilinov.data.ContactMessage;
import com.epam.training.student_arkadii_ilinov.data.ContactMessageFactory;
import com.epam.training.student_arkadii_ilinov.data.User;
import com.epam.training.student_arkadii_ilinov.data.UserFactory;
import com.epam.training.student_arkadii_ilinov.pages.*;
import com.epam.training.student_arkadii_ilinov.steps.UserSteps;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class ContactMessageTest extends BaseTest {
    private static final String EXPECTED_SUCCESS_TEXT = "Thanks for your message! We will contact you shortly.";

    private AccountPage accountPage;

    @BeforeMethod(alwaysRun = true)
    public void logInAsNewUser() {
        User user = UserFactory.createNewUser();
        LoginPage loginPage = new HomePage(getDriver()).open().header().clickSignIn();
        loginPage = UserSteps.register(loginPage, user);
        accountPage = UserSteps.login(loginPage, user);
    }

    @Test(groups = "regression")
    public void testContactMessage() {
        ContactMessage contactMessage = ContactMessageFactory.createNewMessage();
        ContactPage contactPage = accountPage.header().clickContact();
        String actualSuccessText =
                contactPage.selectSubject(contactMessage.subject())
                        .enterMessage(contactMessage.messageText())
                        .clickSend()
                        .getSuccessMessageText();

        assertEquals(actualSuccessText, EXPECTED_SUCCESS_TEXT);

        MessagesPage messagesPage = contactPage.header().clickUserMenu().clickMyMessages();
        List<String> messageSubjects = messagesPage.getMessageSubjects();

        assertTrue(
                messageSubjects.contains(contactMessage.subject()),
                "%s is not in the message subjects list: %s".formatted(contactMessage.subject(), messageSubjects)
        );

        String actualUserMessage = messagesPage.clickDetails(contactMessage.subject()).getMessageText();

        assertEquals(actualUserMessage, contactMessage.messageText());
    }
}

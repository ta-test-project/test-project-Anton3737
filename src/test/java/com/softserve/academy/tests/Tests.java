package com.softserve.academy.tests;

import com.softserve.academy.base.BaseTest;
import com.softserve.academy.model.User;
import com.softserve.academy.repository.UserRepository;
import com.softserve.academy.services.RegistrationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class Tests extends BaseTest {
    private RegistrationService registrationService;

    private static final String BASE_URL = "https://www.greencity.cx.ua/#/greenCity";

    @BeforeEach
    void openPage() {
        driver.get(BASE_URL);
        registrationService = new RegistrationService(driver);
    }

    static List<User> userProvider() {
        return UserRepository.getUsersFromCsv("/registration_data.csv");
    }


    @ParameterizedTest
    @MethodSource("userProvider")
    @DisplayName("Successful registration test")
    void shouldRegisterSuccessfully(User user) {

        registrationService.openRegistrationModal();
        registrationService.register(user);

        String message = registrationService.getSuccessMessage();

        assertTrue(message.contains("successfully registered"));
    }
}

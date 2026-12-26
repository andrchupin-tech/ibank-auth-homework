package ru.netology;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.data.DataGenerator;
import ru.netology.data.RegistrationDto;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class AuthTest {

    @BeforeEach
    void setUp() {
        open("http://localhost:9999");
    }

    @Test
    void shouldLoginWithActiveUser() {
        RegistrationDto user = DataGenerator.generateActiveUser();
        DataGenerator.register(user);

        $("[data-test-id='login'] input").setValue(user.getLogin());
        $("[data-test-id='password'] input").setValue(user.getPassword());
        $("[data-test-id='action-login']").click();

        $("h2").shouldBe(visible).shouldHave(text("Личный кабинет"));
    }

    @Test
    void shouldFailLoginWithWrongPassword() {
        RegistrationDto user = DataGenerator.generateActiveUser();
        DataGenerator.register(user);

        $("[data-test-id='login'] input").setValue(user.getLogin());
        $("[data-test-id='password'] input").setValue("wrong-password");
        $("[data-test-id='action-login']").click();

        $("[data-test-id='error-notification']")
                .shouldBe(visible)
                .shouldHave(text("Ошибка! Неверный логин или пароль"));
    }

    @Test
    void shouldFailLoginWithWrongLogin() {
        RegistrationDto user = DataGenerator.generateActiveUser();
        DataGenerator.register(user);

        $("[data-test-id='login'] input").setValue("wrong-login");
        $("[data-test-id='password'] input").setValue(user.getPassword());
        $("[data-test-id='action-login']").click();

        $("[data-test-id='error-notification']")
                .shouldBe(visible)
                .shouldHave(text("Ошибка! Неверный логин или пароль"));
    }

    @Test
    void shouldFailLoginWithUnregisteredUser() {
        RegistrationDto user = DataGenerator.generateActiveUser();

        $("[data-test-id='login'] input").setValue(user.getLogin());
        $("[data-test-id='password'] input").setValue(user.getPassword());
        $("[data-test-id='action-login']").click();

        $("[data-test-id='error-notification']")
                .shouldBe(visible)
                .shouldHave(text("Ошибка! Неверный логин или пароль"));
        System.out.println("ERROR TEXT: " + $("[data-test-id='error-notification']").getText());
    }

    @Test
    void shouldFailLoginWithBlockedUser() {
        RegistrationDto user = DataGenerator.generateBlockedUser();
        DataGenerator.register(user);

        $("[data-test-id='login'] input").setValue(user.getLogin());
        $("[data-test-id='password'] input").setValue(user.getPassword());
        $("[data-test-id='action-login']").click();

        $("[data-test-id='error-notification']")
                .shouldBe(visible)
                .shouldHave(text("Ошибка! Пользователь заблокирован"));
    }
}
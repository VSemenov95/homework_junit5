package tests;

import data.Gender;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import pages.RegistrationPage;

import java.util.stream.Stream;

class RegistrationFormWithPageObjectTests extends TestBase{
       RegistrationPage registrationPage = new RegistrationPage();
       TestData testData = new TestData();
    @BeforeEach
     void precondition() {
        registrationPage
                .openPage()
                .removeBanner();
    }

    @ValueSource(strings = {"Ivan","Anton"})
    @DisplayName("Проверка успешной регистрации с заполнением всех полей и разным заполнением firstName")
    @ParameterizedTest(name = "Проверка успешной регистрации с заполнением всех полей c firstName = {0}")
    void successfulRegistrationTestWithFullFillingFormAndDifferentName(String firstName) {

        registrationPage
            .setFirstName(firstName)
            .setLastName(testData.lastName)
            .setEmail(testData.email)
            .setGender(testData.gender)
            .setUserNumber(testData.phoneNumber)
            .setDateOfBirth(testData.day,testData.month,testData.year)
            .setSubject(testData.subjects)
            .setHobbies(testData.hobbies)
            .uploadPicture(testData.picture)
            .setCurrentAddress(testData.fullAddress)
            .setStateAndCity(testData.state, testData.city)
            .clickSubmitButton();

        registrationPage
             .checkResult("Student Name", firstName + " " + testData.lastName)
             .checkResult("Student Email", testData.email)
             .checkResult("Gender", testData.gender)
             .checkResult("Mobile","Mobile" + " " + testData.phoneNumber)
             .checkResult("Date of Birth", testData.dateBirth)
             .checkResult("Subjects", testData.subjects)
             .checkResult("Hobbies", testData.hobbies)
             .checkResult("Picture", testData.picture)
             .checkResult("Address", testData.fullAddress)
             .checkResult("State and City", testData.state + " " + testData.city);
    }

    @EnumSource(Gender.class)
    @ParameterizedTest(name = "Проверка успешной регистрации с заполнением всех полей и gender = {0}")
    @DisplayName("Проверка успешной регистрации с заполнением всех полей и разным заполнением gender")
    void successfulRegistrationTestWithFullFillingFormAndDifferentGender(Gender gender) {
        registrationPage
                .setFirstName(testData.firstName)
                .setLastName(testData.lastName)
                .setEmail(testData.email)
                .setGender(gender.name())
                .setUserNumber(testData.phoneNumber)
                .setDateOfBirth(testData.day,testData.month,testData.year)
                .setSubject(testData.subjects)
                .setHobbies(testData.hobbies)
                .uploadPicture(testData.picture)
                .setCurrentAddress(testData.fullAddress)
                .setStateAndCity(testData.state, testData.city)
                .clickSubmitButton();

        registrationPage
                .checkResult("Student Name", testData.fullName)
                .checkResult("Student Email", testData.email)
                .checkResult("Gender", gender.name())
                .checkResult("Mobile","Mobile" + " " + testData.phoneNumber)
                .checkResult("Date of Birth", testData.dateBirth)
                .checkResult("Subjects", testData.subjects)
                .checkResult("Hobbies", testData.hobbies)
                .checkResult("Picture", testData.picture)
                .checkResult("Address", testData.fullAddress)
                .checkResult("State and City", testData.state + " " + testData.city);
    }

    @CsvSource(value={
            "Ivanov, Male",
            "Petrov, Female"
    }
    )
    @DisplayName("Проверка регистрации с заполнением только обязательных полей")
    @ParameterizedTest(name="Проверка регистрации с заполнением только обязательных полей со значениями lastName={0} и gender = {1}")
    void successfulFillingRequiredFieldsForm(String lastName, String gender) {
        registrationPage
                .setFirstName(testData.firstName)
                .setLastName(lastName)
                .setGender(gender)
                .setUserNumber(testData.phoneNumber)
                .clickSubmitButton();

        registrationPage
                .checkResult("Student Name", testData.firstName + " " + lastName)
                .checkResult("Gender", gender)
                .checkResult("Mobile","Mobile" + " " + testData.phoneNumber);
    }


    static Stream<Arguments> checkRegistrationWithoutFirstName(){
        return Stream.of(
                Arguments.of(
                        "Ivanov",
                        String.valueOf(Gender.Female),
                        "89005000505"
                ),
                Arguments.of(
                        "Petrov",
                        String.valueOf(Gender.Male),
                        "8800900391"
                ),
                Arguments.of                (
                        "Kirillov",
                        String.valueOf(Gender.Other),
                        "85003009191"
                )
        );
    }
    @MethodSource
    @DisplayName("Неуспешная регистрации при незаполненном поле firstName")
    @ParameterizedTest(name = "Неуспешная регистрации при незаполненном поле firstName и заполненными полями lastName = {0}, gender = {1} и phoneNumber = {2}")
    void checkRegistrationWithoutFirstName(String lastName, String gender, String phoneNumber) {
        registrationPage
                .setFirstName("")
                .setLastName(lastName)
                .setGender(gender)
                .setUserNumber(phoneNumber)
                .clickSubmitButton()
                .checkTitleForm();
    }

    @CsvFileSource(resources = "/testData.csv")
    @DisplayName("Неуспешная регистрации при незаполненном поле firstName")
    @ParameterizedTest(name = "Неуспешная регистрации при незаполненном поле firstName и заполненными полями lastName = {0}, phoneNumber = {1}")
    void checkRegistrationWithoutFirstNameWithTestDataFromFile(String lastName, String phoneNumber) {
        registrationPage
                .setFirstName("")
                .setLastName(lastName)
                .setGender(testData.gender)
                .setUserNumber(phoneNumber)
                .clickSubmitButton()
                .checkTitleForm();
    }
}


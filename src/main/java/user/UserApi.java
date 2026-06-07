package user;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserApi {
    @Step("Создание пользователя: емайл = {user.email}, имя = {user.name}, пароль = {user.password}")
    public String create(User user) {
        return given()
                .log().all()
                .baseUri("https://stellarburgers.education-services.ru")
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post("api/auth/register")
                .then()
                .log().all()
                .extract().response()
                .path("accessToken");
    }

    @Step("Логин пользователя = {userCredentials.email}")
    public String login(User user) {
        return given()
                .log().all()
                .baseUri("https://stellarburgers.education-services.ru")
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post("api/auth/login")
                .then()
                .log().all()
                .extract().response()
                .path("accessToken");
    }


    @Step("Удаление пользователя")
    public Response delete(String accessToken) {
        return given()
                .log().all()
                .baseUri("https://stellarburgers.education-services.ru")
                .contentType(ContentType.JSON)
                .header("Authorization", accessToken)
                .when()
                .delete("api/auth/user")
                .then()
                .log().all()
                .extract().response();
    }
}


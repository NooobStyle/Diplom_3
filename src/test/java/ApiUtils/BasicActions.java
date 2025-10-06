package ApiUtils;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class BasicActions {
    @Step("Remove user")
    public void deleteUser(String token){
        given()
                .spec(RequestSpec.getSpec())
                .header("Authorization", token)
                .delete("/api/auth/user")
                .then()
                .statusCode(202);
    }

    @Step("User login")
    public Response userLogin(LoginData loginData){
        return given()
                .spec(RequestSpec.getSpec())
                .header("Content-type", "application/json")
                .and()
                .body(loginData)
                .post("/api/auth/login");
    }

    @Step("User login")
    public String getToken(LoginData loginData){
        Response response = userLogin(loginData);
        return response.jsonPath().getString("accessToken");
    }

    @Step("Create user")
    public Response createUser(CreateUserData createUserData){
        return given()
                .spec(RequestSpec.getSpec())
                .header("Content-type", "application/json")
                .and()
                .body(createUserData)
                .post("/api/auth/register");
    }

}

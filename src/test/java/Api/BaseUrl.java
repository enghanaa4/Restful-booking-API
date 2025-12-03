package Api;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.*;

public class BaseUrl {

    public static void setBaseUrl(){
       RestAssured.baseURI="https://restful-booker.herokuapp.com";
    }
}

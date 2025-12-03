package Api;

import Pojo.AuthResponse;
import Pojo.CreateRequest;
import Pojo.CreateResponse;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.given;

public class GetBooking  {
 String token;
 int bookingid;

    public static Response getAllBookingId() {
        //set baseurl
        BaseUrl.setBaseUrl();

        //specification of request :
        //**content type :json

        RequestSpecification getReq = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .addHeader("accept", "application/json")
                .build();

        //send request **post method and **response AuthResponse pojo class
        RequestSpecification request = given().log().all().spec(getReq);
        Response response = request.when().get("/booking")
                .then().log().all().extract().response();
  return response;
    }

    //get booking info
    public static Response getBooking(int bookingid) {
        //set baseurl
        BaseUrl.setBaseUrl();

        //specification of request :
        //**content type :json

        RequestSpecification getReq = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .addHeader("accept", "application/json")
                .addPathParam("id",bookingid)
                .build();

        //send request **post method and **response AuthResponse pojo class
        RequestSpecification request = given().log().all().spec(getReq);
        Response response = request.when().get("/booking/{id}")
                .then().log().all().extract().response();

      return response;
    }




    public static void getAllBookingId_usingName(String firstname,String lastname) {
        //set baseurl
        BaseUrl.setBaseUrl();

        //specification of request :
        //**content type :json

        RequestSpecification getReq = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .addHeader("accept", "application/json")
                .addQueryParam("firstname",firstname)
                .addQueryParam("lastname",lastname)
                .build();

        //send request **post method and **response AuthResponse pojo class
        RequestSpecification request = given().log().all().spec(getReq);
        String response = request.when().get("/booking")
                .then().log().all().extract().response().asString();

    }

    public static void getAllBookingId_usingCheck(String checkin,String checkout) {
        //set baseurl
        BaseUrl.setBaseUrl();

        //specification of request :
        //**content type :json

        RequestSpecification getReq = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .addHeader("accept", "application/json")
                .addQueryParam("checkin",checkin)
                .addQueryParam("checkout",checkout)
                .build();

        //send request **post method and **response AuthResponse pojo class
        RequestSpecification request = given().log().all().spec(getReq);
        String response = request.when().get("/booking")
                .then().log().all().extract().response().asString();

    }

}
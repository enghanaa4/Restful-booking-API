package Api;

import Pojo.AuthResponse;
import Pojo.BookingDatesCreate;
import Pojo.CreateRequest;
import Pojo.CreateResponse;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

import java.util.*;

import static io.restassured.RestAssured.given;

public class UpdateBooking {




   //using put method
    public static Response updateBooking(String token, int bookingid ) {
        //set baseurl
        BaseUrl.setBaseUrl();

        //set request body
        //*
        List<String> data= new ArrayList<>(Arrays.asList("Jims", "Brown", "111", "true", "2018-01-01", "2019-01-01", "Breakfast"));
        //CreateRequest update = new CreateRequest(data);
        CreateRequest update = new CreateRequest();
        update.setFirstname(data.get(0));
        update.setLastname(data.get(1));
        update.setTotalprice(Integer.parseInt(data.get(2)));
        update.setDepositpaid(Boolean.parseBoolean(data.get(3)));
        update.setBookingdates(new BookingDatesCreate(data.get(4),data.get(5)));
        update.setAdditionalneeds(data.get(6));
        //specification of request :
        //**content type :json

        RequestSpecification updateReq = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .addHeader("accept", "application/json")
                .addPathParam("id",bookingid)
                .addCookie("token",token)
                .addHeader("Authorization","Basic YWRtaW46cGFzc3dvcmQxMjM=")
                .build();

        //send request
        RequestSpecification request = given().log().all().spec(updateReq).body(update);
        Response response = request.when().put("/booking/{id}")
                .then().log().all().extract().response();
 return response;

    }


    //using patch method
    public static  Response PartialUpdateBooking(  String token, int bookingid) {
        //set baseurl
        BaseUrl.setBaseUrl();

        //set request body using hash map
        //*
        Map<String,Object> updatedata= new HashMap<>();
        updatedata.put("firstname","hanaa");
        updatedata.put("lastname","ahmed");

        //specification of request :
        //**content type :json

        RequestSpecification updateReq = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .addHeader("accept", "application/json")
                .addPathParam("id",bookingid)
                .addCookie("token",token)
                .addHeader("Authorization","Basic YWRtaW46cGFzc3dvcmQxMjM=")
                .build();

        //send request
        RequestSpecification request = given().log().all().spec(updateReq).body(updatedata);
        Response response = request.when().patch("/booking/{id}")
                .then().log().all().extract().response();
  return response;

    }
}

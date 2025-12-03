package Api;

import Pojo.*;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.given;



public class CreateBooking extends BaseUrl {
    public CreateBooking(){}

    //create
    public static genericResponse<CreateResponse> getCreateResponse_pojo() {
        //set baseurl
        BaseUrl.setBaseUrl();

        //set request body
        //*
        List<String> data= new ArrayList<>(Arrays.asList("hanaa", "hanaa", "111", "true", "2018-01-01", "2019-01-01", "Breakfast"));
       // CreateRequest create = new CreateRequest(data);
        CreateRequest create = new CreateRequest();
        create.setFirstname(data.get(0));
        create.setLastname(data.get(1));
        create.setTotalprice(Integer.parseInt(data.get(2)));
        create.setDepositpaid(Boolean.parseBoolean(data.get(3)));
        create.setBookingdates(new BookingDatesCreate(data.get(4),data.get(5)));
        create.setAdditionalneeds(data.get(6));

        //specification of request :
        //**content type :json

        RequestSpecification createReq = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .addHeader("accept","application/json")
                .build();

        //send request **post method and **response AuthResponse pojo class
        RequestSpecification request = given().log().all().spec(createReq).body(create);
        Response response = request.when().post("/booking")
                .then().log().all().extract().response();

        int statusecode=response.statusCode();
        long time= response.time();

        // Content-Type
        CreateResponse res=null;
        String contentType = response.getContentType();
        if (contentType != null && contentType.contains("application/json; charset=utf-8")) {
            res=response.as(CreateResponse.class);
        }


        return new genericResponse<CreateResponse>(statusecode,time,res);
    }

  public static int getBookingId(CreateResponse response){
      int bookingId=response.getBookingid();
        return bookingId;
  }
}

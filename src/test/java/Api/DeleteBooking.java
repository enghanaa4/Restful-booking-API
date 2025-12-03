package Api;

import Pojo.AuthResponse;
import Pojo.CreateResponse;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DeleteBooking {


    public static Response deleteBooking(String token, int bookingid ) {
        //set baseurl
        BaseUrl.setBaseUrl();

        //specification of request :
        //**content type :json
 System.out.println(bookingid);
        System.out.println(token);
        RequestSpecification deleteReq = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .addHeader("accept", "application/json")
                .addPathParam("id",bookingid)
                .addCookie("token",token)
                .addHeader("Authorization","Basic YWRtaW46cGFzc3dvcmQxMjM=")
                .build();

        //send request **post method and **response AuthResponse pojo class
        RequestSpecification request = given().log().all().spec(deleteReq);
        Response response = request.when().delete("/booking/{id}")
                .then().log().all().extract().response();

   return response;
    }
}

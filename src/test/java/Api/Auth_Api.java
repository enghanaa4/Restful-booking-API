package Api;

import Pojo.*;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.RestAssured.*;
import Pojo.AuthRequest;
import Pojo.AuthResponse;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Auth_Api extends BaseUrl{


    public static genericResponse<AuthResponse> getAuthResponse_pojo(){
        //set baseurl
         BaseUrl.setBaseUrl();

        //set username and password using AuthRequest pojo class for request body
        AuthRequest auth=new AuthRequest("admin","password123");

        //specification of request :
        //**content type :json

        RequestSpecification authreq=new RequestSpecBuilder()
                                   .setContentType(ContentType.JSON)
                                    .build();

        //send request **post method and **response AuthResponse pojo class
        RequestSpecification request=given().log().all().spec(authreq).body(auth);
         Response response= request.when().post("/auth")
                               .then().log().all().extract().response();
         int statusecode=response.statusCode();
         long time= response.time();
         System.out.println(time);
         AuthResponse res=response.as(AuthResponse.class);
         return new genericResponse<AuthResponse>(statusecode,time,res);

    }

 public static String getAuthToken(AuthResponse response) {
     String Token = response.getToken();
     return Token;
 }
}

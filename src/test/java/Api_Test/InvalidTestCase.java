package Api_Test;

import Api.Auth_Api;
import Api.CreateBooking;
import Api.DeleteBooking;
import Api.GetBooking;
import Pojo.AuthResponse;
import Pojo.CreateResponse;
import Pojo.genericResponse;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InvalidTestCase {

    //verify that user can login with valid credentials
    @Test
    public void testLoginWithInvalidCredentials(){
        genericResponse<AuthResponse> res= Auth_Api.getAuthResponse_pojo();
        //status code
        Assert.assertEquals(res.getStatuscode(), 200);
        Assert.assertNull(res.getPojoResponse().getToken());

    }
    @Test
    public void testCreateBookingWithMissingMandatoryField(){
        genericResponse<CreateResponse> res= CreateBooking.getCreateResponse_pojo();
        //status code
        //internal server error
        Assert.assertEquals(res.getStatuscode(), 500,"Internal Server Error");
        Assert.assertTrue(res.getTime()<3000);
    }

    @Test
    public void testGetBookingWithInValidId(){
        int invalidid=23490;

        //get booking
        Response response= GetBooking.getBooking(invalidid);
        long time =response.time();
        int statuscode=response.statusCode();
        //respone content type
        String contenttye=response.contentType();



        //status code
        Assert.assertEquals(statuscode, 404);
        Assert.assertNotEquals(contenttye,"application/json; charset=utf-8");
        Assert.assertTrue(time<3000);


        System.out.println(response.time());
        System.out.println(contenttye);

    }

    @Test
    public void testDeleteBookingVerifyWithInValidId(){
        //get token
        genericResponse<AuthResponse> res=Auth_Api.getAuthResponse_pojo();
        String token=res.getPojoResponse().getToken();

        //get  bookingid
        int invalidid=23490;

        //delete booking
        Response response= DeleteBooking.deleteBooking(token, invalidid );

        long time =response.time();
        int statuscode=response.statusCode();
        //respone content type
        String contenttye=response.contentType();
          String body=response.asString();

        //status code
        Assert.assertEquals(statuscode, 405);
        Assert.assertNotEquals(contenttye,"application/json; charset=utf-8");
        Assert.assertTrue(time<3000);
        Assert.assertEquals(body,"Method Not Allowed");


        System.out.println(response.time());
        System.out.println(contenttye);

    }
    @Test
    public void testDeleteBookingVerifyWithInValidToken(){
        //get token
        String invalidtoken="1234";

        //create booking
        genericResponse<CreateResponse> create=CreateBooking.getCreateResponse_pojo();
        int id=create.getPojoResponse().getBookingid();
        System.out.println(id);

        //delete booking
        Response response=DeleteBooking.deleteBooking(invalidtoken, id );

        long time =response.time();
        int statuscode=response.statusCode();
        //respone content type
        String contenttye=response.contentType();
        String body=response.asString();

        //status code
        Assert.assertEquals(statuscode, 403);
        Assert.assertNotEquals(contenttye,"application/json; charset=utf-8");
        Assert.assertTrue(time<3000);
        Assert.assertEquals(body,"Forbidden");


        System.out.println(response.time());
        System.out.println(contenttye);

    }

}


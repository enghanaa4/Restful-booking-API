package Api_Test;
import Api.*;
import Pojo.*;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;




public class ValiedTestCase extends AllureFilter{
     public ValiedTestCase(){}
    //verify that user can login with valid credentials
    @Test(priority = 1)
    public static void testLoginWithValidCredentials(){
        genericResponse<AuthResponse> res=Auth_Api.getAuthResponse_pojo();
        //status code
        Assert.assertEquals(res.getStatuscode(), 200);
        Assert.assertNotNull(res.getPojoResponse().getToken());

        Assert.assertTrue(res.getTime()<3000);

    }

    @Test(priority = 2)
    public void testCreateBookingWithValidCredentials(){
        genericResponse<CreateResponse> res=CreateBooking.getCreateResponse_pojo();
        //status code
        Assert.assertEquals(res.getStatuscode(), 200);
        Assert.assertNotNull(res.getPojoResponse().getBookingid());
        System.out.println(res.getTime());
        Assert.assertTrue(res.getTime()<3000);
    }

   @Test
   public void testGetBookingWithValidId(){
        //create booking
       genericResponse<CreateResponse> create=CreateBooking.getCreateResponse_pojo();
       int id=create.getPojoResponse().getBookingid();

        //get booking
       Response response=GetBooking.getBooking(id );
       long time =response.time();
       int statuscode=response.statusCode();
       //respone content type
       String contenttye=response.contentType();
       JsonPath res=response.jsonPath();
       String firstname=res.getString("firstname");
       //status code
       Assert.assertEquals(statuscode, 200);
       Assert.assertEquals(contenttye,"application/json; charset=utf-8");
       Assert.assertTrue(time<3000);
       Assert.assertEquals(firstname,"hanaa");
       System.out.println(response.time());
       System.out.println(contenttye);

   }


    @Test
    public void testGetBookingIds(){
        //create booking
        genericResponse<CreateResponse> create=CreateBooking.getCreateResponse_pojo();

        Response response=GetBooking.getAllBookingId();
        long time =response.time();
        int statuscode=response.statusCode();
        //respone content type
        String contenttye=response.contentType();
        JsonPath res=response.jsonPath();

        //status code
        Assert.assertEquals(statuscode, 200);
        Assert.assertEquals(contenttye,"application/json; charset=utf-8");
        Assert.assertTrue(time<3000);
        Assert.assertTrue(res.getList( "bookingid").size()>0);


    }



    @Test
    public void testDeleteBookingVerifyWithValidId(){
        //get token
        genericResponse<AuthResponse> res=Auth_Api.getAuthResponse_pojo();
        String token=res.getPojoResponse().getToken()
                ;
        //create booking
        genericResponse<CreateResponse> create=CreateBooking.getCreateResponse_pojo();
        int id=create.getPojoResponse().getBookingid();

        //delete booking
        Response response=DeleteBooking.deleteBooking(token, id );

        long time =response.time();
        int statuscode=response.statusCode();
        //respone content type
        String contenttye=response.contentType();


        //status code
        Assert.assertEquals(statuscode, 201);
        Assert.assertNotEquals(contenttye,"application/json; charset=utf-8");
        Assert.assertTrue(time<3000);

        //get booking to sure it deleted
        Response getresponse=GetBooking.getBooking(id );

        int getstatuscode=getresponse.statusCode();
        Assert.assertEquals(getstatuscode, 404);

        System.out.println(response.time());
        System.out.println(contenttye);

    }
    @Test
    public void testUpdateBookingVerifyWithValidId(){
        //get token
        genericResponse<AuthResponse> res=Auth_Api.getAuthResponse_pojo();
        String token=res.getPojoResponse().getToken();
        //create booking
        genericResponse<CreateResponse> create=CreateBooking.getCreateResponse_pojo();
        int id=create.getPojoResponse().getBookingid();

        //update booking
        Response response=UpdateBooking.updateBooking(token,id);
        JsonPath js=response.jsonPath();
        long time =response.time();
        int statuscode=response.statusCode();
        //respone content type
        String contenttye=response.contentType();


        //status code
        Assert.assertEquals(statuscode, 200);
        Assert.assertEquals(contenttye,"application/json; charset=utf-8");
        Assert.assertTrue(time<3000);
        Assert.assertTrue(js.getMap("$").containsKey("firstname"));
        System.out.println(response.time());
        System.out.println(contenttye);

        //get booking to sure it is updated
        Response getresponse=GetBooking.getBooking(id );

        int getstatuscode=getresponse.statusCode();
        Assert.assertEquals(getstatuscode, 200);


    }

    @Test(dependsOnMethods = {"testLoginWithValidCredentials","testCreateBookingWithValidCredentials"})
    public void testPartialUpdateBookingVerifyWithValidId(){
        //get token
        genericResponse<AuthResponse> res=Auth_Api.getAuthResponse_pojo();
        String token=res.getPojoResponse().getToken()
                ;
        //create booking
        genericResponse<CreateResponse> create=CreateBooking.getCreateResponse_pojo();
        int id=create.getPojoResponse().getBookingid();

        //update booking
        Response response=UpdateBooking.PartialUpdateBooking(   token, id);
        JsonPath js=response.jsonPath();
        long time =response.time();
        int statuscode=response.statusCode();
        //respone content type
        String contenttye=response.contentType();


        //status code
        Assert.assertEquals(statuscode, 200);
        Assert.assertEquals(contenttye,"application/json; charset=utf-8");
        Assert.assertTrue(time<3000);
        Assert.assertTrue(js.getMap("$").containsKey("firstname"));
        System.out.println(response.time());
        System.out.println(contenttye);

        //get booking to sure it is updated
        Response getresponse=GetBooking.getBooking(id );

        int getstatuscode=getresponse.statusCode();
        Assert.assertEquals(getstatuscode, 200);


    }




}

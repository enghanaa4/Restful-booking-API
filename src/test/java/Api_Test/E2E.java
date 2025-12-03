package Api_Test;

import Api.*;
import Pojo.AuthResponse;
import Pojo.CreateResponse;
import Pojo.genericResponse;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class E2E {
    @Test
    public void end2endbooking(){

       //login with valid username  and password
        genericResponse<AuthResponse> login= Auth_Api.getAuthResponse_pojo();
        String token=login.getPojoResponse().getToken();
        Assert.assertEquals(login.getStatuscode(), 200);

        //create booking with valid data
        genericResponse<CreateResponse> create=CreateBooking.getCreateResponse_pojo();
        int id=create.getPojoResponse().getBookingid();
        Assert.assertEquals(create.getStatuscode(), 200);

        //get booking info
        Response get= GetBooking.getBooking(id );
        Assert.assertEquals(get.statusCode(), 200);

        //update booking
        Response update= UpdateBooking.updateBooking(token,id);
        Assert.assertEquals(update.statusCode(), 200);

        //get booking after update
        Response response= GetBooking.getBooking(id );
        Assert.assertEquals(response.statusCode(), 200);

        //partial update
        Response partialupdate=UpdateBooking.PartialUpdateBooking(   token, id);
        Assert.assertEquals(partialupdate.statusCode(), 200);

        //get booking after update
        Response res= GetBooking.getBooking(id );
        Assert.assertEquals(res.statusCode(), 200);

        //delete booking
        Response delete= DeleteBooking.deleteBooking(token, id );
        Assert.assertEquals(delete.statusCode(), 201);

        //get booking after delete
        Response resdelete= GetBooking.getBooking(id );
        Assert.assertEquals(resdelete.statusCode(), 404);

    }
}

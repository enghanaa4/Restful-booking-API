package Pojo;

public class CreateResponse {

    int bookingid;
    CreateRequest booking;
    public CreateResponse(){

    }
   /* public CreateResponse(int bookingid,CreateRequest booking){
        this.bookingid=bookingid;
        this.booking=booking;
    }*/

    public CreateRequest getBooking() {
        return booking;
    }

    public void setBooking(CreateRequest booking) {
        this.booking = booking;
    }


    public int getBookingid() {
        return bookingid;
    }

    public void setBookingid(int bookingid) {
        this.bookingid = bookingid;
    }



}

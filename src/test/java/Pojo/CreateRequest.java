package Pojo;

import java.util.List;

/*{
        "firstname" : "Jim",
        "lastname" : "Brown",
        "totalprice" : 111,
        "depositpaid" : true,
        "bookingdates" : {
        "checkin" : "2018-01-01",
        "checkout" : "2019-01-01"
        },
        "additionalneeds" : "Breakfast"
        }'*/
public class CreateRequest {

    String firstname;
    String lastname;
    int  totalprice;
    boolean depositpaid;
    BookingDatesCreate bookingdates;
    String additionalneeds;
  public CreateRequest(){}
   /* public CreateRequest(List<String> data){
       firstname=data.get(0);
       lastname=data.get(1);
       totalprice=Integer.parseInt(data.get(2));
       depositpaid=Boolean.parseBoolean(data.get(3));
       bookingdates=new BookingDatesCreate(data.get(4),data.get(5));
        additionalneeds=data.get(6);

    }*/
    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }


    public int getTotalprice() {
        return totalprice;
    }

    public void setTotalprice(int totalprice) {
        this.totalprice = totalprice;
    }



    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public boolean getDepositpaid() {
        return depositpaid;
    }

    public void setDepositpaid(boolean depositpaid) {
        this.depositpaid = depositpaid;
    }



    public BookingDatesCreate getBookingdates() {
        return bookingdates;
    }

    public void setBookingdates(BookingDatesCreate bookingdates) {

        this.bookingdates = bookingdates;

    }



    public String getAdditionalneeds() {
        return additionalneeds;
    }

    public void setAdditionalneeds(String additionalneeds) {
        this.additionalneeds = additionalneeds;
    }



}

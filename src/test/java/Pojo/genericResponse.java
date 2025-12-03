package Pojo;

public class genericResponse<T> {
    int statuscode;
    long time;
    T pojoResponse;



    public genericResponse(int statuscode,long time,
    T pojoResponse){
        this.statuscode=statuscode;
        this.time=time;
        this.pojoResponse=pojoResponse;
    }


    public int getStatuscode() {
        return statuscode;
    }

    public void setStatuscode(int statuscode) {
        this.statuscode = statuscode;
    }



    public T getPojoResponse() {
        return pojoResponse;
    }

    public void setPojoResponse(T pojoResponse) {
        this.pojoResponse = pojoResponse;
    }
    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }




}

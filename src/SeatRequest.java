//koltuk bekleyen müşterilerin isteği
public class SeatRequest {
    //isim neden eklendi
    private final String movieName;
    private final String customerName;
    private final long requestTime;
    private final int customerId;

    //constructor: istek zamanı burdan alınır
    public SeatRequest(int customerId, String movieName, String customerName){
        this.movieName =movieName;
        this.customerId=customerId;
        this.requestTime = System.currentTimeMillis();
        this.customerName =customerName;
    }
    public int getCustomerId(){
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public long getRequestTime(){
        return requestTime;
    }

    public String getMovieName(){
        return movieName;
    }
    //isteğin bellekteki adresi yerine okunur bir şekilde yazdırır
    @Override
    public String toString(){
        return "müşteri" + customerId+ "|"+ customerName+ "|"+movieName+"|istenen zaman:"+ requestTime;
    }

}

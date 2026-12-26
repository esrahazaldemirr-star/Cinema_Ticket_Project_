
// tek bir sinema biletinin bilgilerini tutar
public class Ticket {
    private final int ticketId;
    private final String customerName;
    private final String movieName;
    private final String seatNumber;
    private final String showTime;

    //constructor: yeni biletler ilk defa oluşturulurken ilk değerlerini burada alırlar
    public Ticket(int ticketId, String customerName, String movieName, String seatNumber, String showTime){
        this.ticketId= ticketId;
        this.showTime=showTime;
        this.seatNumber=seatNumber;
        this.movieName=movieName;
        this.customerName=customerName;
    }
    // getter metotları:
    public int getTicketId(){
        return ticketId;
    }
    public String getCustomerName(){
        return customerName;
    }
    public String getSeatNumber(){
        return seatNumber;
    }
    public String getMovieName(){
        return movieName;
    }
    public String getShowTime(){
        return showTime;
    }
    // toString: biletleri bellekteki adreslerinin yerine okunur şekilde yazdırır
    @Override
    public String toString(){
        return "bilet numarası :"+ ticketId + "|" + customerName +"|" + movieName + "| gösterim zamanı :"+ showTime +"| koltuk numarası :"+ seatNumber;
    }
}
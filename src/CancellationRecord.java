//iptal edilen biletin kaydını tutar
public class CancellationRecord {
    private final int ticketId;
    private final String customerName;
    private final long cancellationTime;
    //consturctor: ilk değerleri alır
    public CancellationRecord(int ticketId, String customerName, long cancellationTime){
        this.ticketId=ticketId;
        this.cancellationTime=cancellationTime;
        this.customerName=customerName;

    }
    public int getTicketId(){
        return ticketId;
    }
    public long getCancellationTime(){
        return cancellationTime;
    }
    public String getCustomerName(){
        return customerName;
    }
    //kaydı okunur şekilde yazdırır
    @Override
    public String toString(){
        return "bilet"+ticketId+ "|"+ customerName+ "|"+ cancellationTime+" iptal edildi";
    }


}
//liste,stack ve kuyruk burada birleşir
public class CinemaSystem {
    private static final int SEATS_PER_ROW= 5;
    private static final char[] ROWS  ={ 'A', 'B', 'C'};
    private final TicketList tickets= new TicketList();
    private final SeatQueue waiting=new SeatQueue();
    private final CancellationStack cancellations= new CancellationStack();
    //ekleme metotları
    public void addTicket(Ticket ticket){
        if (!tickets.addTicket(ticket)){
            System.out.println("bu bilet numarası zaten var: "+ ticket.getTicketId());
        }
    }
    public void addSeatRequest(SeatRequest request){
        waiting.enqueue(request);
    }
    public void addCancellationRecord(CancellationRecord record){
        cancellations.push(record);
    }
    //filmin gösterim saati
    private String showTimeOf(String movieName){
        switch (movieName) {
            case "mavi boncuk": return "21:15";
            case "ölü ozanlar derneği": return "14:30";
            case "marslı": return "14:00";
            case "bayan peregrine'nin tuhaf çocukları": return "18:45";
            case "uzaylı": return "18:00";
            case "thor:karanlık dünya": return "19:15";
            case "cindirella": return "14:30";
            case "karayip korsanları:siyah incinin laneti": return "17:00";
            case "3 idiots": return "16:15";
            default:   return null;
        }
    }
    //ilk boş koltuğu bulur
    private String findFreeSeat(String movieName){
        for(char row:ROWS){
            for (int n = 1; n<= SEATS_PER_ROW; n++){
                String seat ="" +row + n;
                if (!tickets.isSeatTaken(movieName,seat)){
                    return seat;
                }
            }
        }
        return null;

    }
    //bilet oluşturup koltuğu verir
    private void giveSeat(SeatRequest request, String seat) {
        Ticket ticket = new Ticket(tickets.maxTicketId()+1, request.getCustomerName(),request.getMovieName(), seat, showTimeOf(request.getMovieName()));
        tickets.addTicket(ticket);
        System.out.println("koltuk verildi:"+ticket);
    }
    //sıradaki müşteriye koltuk verir
    public void processWaitingCustomer(){
        SeatRequest next = waiting.peek();
        if(next==null){
            System.out.println("bekleyen müşteri yok");
            return;
        }
        String seat =showTimeOf(next.getMovieName())==null ? null : findFreeSeat(next.getMovieName());
        if(seat ==null){
            System.out.println( next +"için boş koltuk yok");
            return;
        }
        giveSeat(waiting.dequeue(), seat);
    }
    //akıllı iptal: siler, kaydeder ve koltuğu devreder
    public void cancelTicket(int ticketId){
        Ticket ticket=tickets.findTicket(ticketId);
        if(ticket== null){
            System.out.println("bilet bulunamadı" + ticketId);
            return;
        }
        tickets.removeTicket(ticketId);
        cancellations.push(new CancellationRecord(ticketId,ticket.getCustomerName(),System.currentTimeMillis()));
        System.out.println("\niptal edildi: " + ticket);

        SeatRequest match= waiting.removeFirstByMovie(ticket.getMovieName());
        if(match!=null) {
            giveSeat(match, ticket.getSeatNumber());
        }
    }
    //koltuk haritası: x dolu , nokta boş demek
    public void printSeatMap(String movieName){
        System.out.println("\n koltuk haritası: " + movieName + " (X =dolu, . =boş)");
        System.out.println("  1 2 3 4 5");
        for(char row :ROWS) {
            System.out.print(row);
            for (int number=1; number<=SEATS_PER_ROW; number++) {
                boolean taken = tickets.isSeatTaken(movieName, "" + row + number);
                System.out.print(taken? " X":" .");
            }
            System.out.println();
        }
    }

    //üç yapının son durumu
    public void printSystemState(){
        System.out.println("\n~~~~ aktif biletler ~~~~");
        tickets.printList();
        System.out.println("\n~~~~ bekleme sırası ~~~~");
        waiting.printQueue();
        System.out.println("\n~~~~ iptal edilenler ~~~~");
        cancellations.printStack();
    }

    //sıralayıp yazdırır
    public void printSortedByShowTime(){
        tickets.sortByShowTime();
        System.out.println("\n~~~~~ biletler gösterim zamanına göre sıralandı ~~~~~");
        tickets.printList();
    }
}
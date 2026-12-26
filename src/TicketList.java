// aktif rezervasyonu tutan bağlı liste
public class TicketList {
    //node'un içinde bir bilet ve bir sonraki node'un referansı vardır
    private static class Node{
        private final Ticket ticket;
        private Node next;
        private Node(Ticket ticket){
            this.ticket=ticket;
        }
    }
    //head: listenin ilk node'unu gösterir liste boşsa null olur
    private Node head;
    //ekleme: ıd kontrolünden sonra liste boşsa başa değilse sona ekler
    public boolean addTicket(Ticket t){
        // aynı ıd ile ikinci bir bilet eklemesin diye bu kontrol yapılır
        if(findTicket(t.getTicketId()) !=null){
            return false;
        }
        Node newNode= new Node(t);
        if(head== null){
            head= newNode;
            return true;
        }
        Node current =head;
        //while döngüsü next değeri null olan son node'da durur
        while(current.next !=null){
            current=current.next;
        }
        current.next=newNode;
        return true;
    }
    //previous: bağlantıyı atlayarak siler O(n)
    public boolean removeTicket(int id){
        Node previous=null;

        Node current = head;
        while(current !=null){
            if(current.ticket.getTicketId()==id){
                //ilk elemanın öncesi yoktur bu yüzden  head kaydırlır
                if(previous ==null){
                    head=current.next;
                }else{
                    previous.next=current.next;
                }
                return true;
            }
            previous=current;
            current=current.next;
        }
        return false;
    }
    //findTicket sırayla arar bulunmazsa null döner O(n)
    public Ticket findTicket(int id){
        Node current=head;
        while(current!=null){
            if(current.ticket.getTicketId()==id){
                return current.ticket;
            }
            current= current.next;
        }
        return null;
    }
    //printList tüm biletleri yazdırır liste boşsa aktif rezervasyon buluunamadı yazar
    public void printList(){
        if(head==null){
            System.out.println("aktif rezervasyon bulunamadı");
            return;
        }
        for(Node current=head; current !=null; current=current.next){
            System.out.println(current.ticket);
        }
    }
    //koltuk dolu mu kontrolü yapar
    public boolean isSeatTaken(String movieName, String seatNumber){
        for(Node current=head; current!=null; current=current.next){
            if(current.ticket.getMovieName().equals(movieName)&& current.ticket.getSeatNumber().equals(seatNumber)){
                return true;
            }
        }
        return false;
    }
    //en büyük bilet numarasını arar
    public int maxTicketId(){
        int max=0;
        for(Node current=head; current!=null; current=current.next){
            max=Math.max(max, current.ticket.getTicketId());
        }
        return max;
    }
    //saate göre sıralar merge sort O(nlogn)
    public void sortByShowTime(){
        head=mergeSort(head);
    }
    //liste nasıl ikiye bölünüyor
    private Node mergeSort(Node start){
        if(start==null ||start.next==null){
            return start;
        }
        Node slow=start;
        Node fast=start.next;
        while(fast!=null&&fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        Node secondHalf=slow.next;
        slow.next=null;
        return merge(mergeSort(start), mergeSort(secondHalf));
    }
    //iki sıralı parçayı birleştirir
    private Node merge(Node a, Node b){
        if(a==null){
            return b;
        }
        if(b==null){
            return a;
        }
        if(a.ticket.getShowTime().compareTo(b.ticket.getShowTime())<=0){
            a.next=merge(a.next, b);
            return a;
        }
        b.next=merge(a, b.next);
        return b;
    }
}
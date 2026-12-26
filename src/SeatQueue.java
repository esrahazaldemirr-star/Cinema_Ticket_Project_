//kuyruk: ilk giren ilk çıkar FİFO
public class SeatQueue {
    private static class Node{
        private final SeatRequest request;
        private Node next;
        private Node(SeatRequest request){
            this.request= request;
        }
    }
    //front: baş, rear:son, count eleman sayısını temsil eder
    private Node front;
    private Node rear;
    private int count;
    //yeni istekler sona eklenir O(1)
    public void enqueue(SeatRequest rqst){
        Node newNode= new Node(rqst);
        count++;
        if(rear==null){
            front = newNode;
            rear =newNode;
            return;
        }
        rear.next=newNode;
        rear=newNode;

    }
    // elemanları baştan çıkartır O(1)
    public SeatRequest dequeue(){
        if(front==null){
            return null;
        }
        SeatRequest removed =front.request;
        front=front.next;
        count--;
        // kuyruk boşaldıysa rear sıfırlanıyor
        if(front==null){
            rear= null;
        }
        return removed;
    }
    //peek elemanı çıkarmadan sadece bakar
    public SeatRequest peek(){
        return front== null? null: front.request;
    }
    // bekleyen sayısı
    public int size(){
        return count;
    }
    //kuyruğu yazdırır
    public void printQueue(){
        if(front== null){
            System.out.println("bekleyen müşteri yok ");
            return;
        }
        for(Node curr =front; curr !=null; curr=curr.next){
            System.out.println(curr.request);
        }
    }
    //aynı filmi bekleyen iki kişiyi çıkarır
    public SeatRequest removeFirstByMovie(String movieName){
        Node previous=null;
        for(Node current=front; current!=null; current=current.next){
            if(current.request.getMovieName().equals(movieName)){
                if(previous==null){
                    front=current.next;
                }else{
                    previous.next=current.next;
                }
                if(current==rear){
                    rear=previous;
                }
                count--;
                return current.request;
            }
            previous=current;
        }
        return null;
    }
}
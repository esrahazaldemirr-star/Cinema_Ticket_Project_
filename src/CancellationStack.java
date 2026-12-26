//stack: son giren ilk çıkar LİFO
public class CancellationStack {
    private static class Node{
        private final CancellationRecord record;
        private Node next;
        private Node(CancellationRecord record){
            this.record=record;
        }
    }
    //top en üstteki kaydı gösterir
    private Node top;
    //yeni kayıtlar en üste eklenir O(1)
    public void push(CancellationRecord record){
        Node newNode= new Node(record);
        newNode.next=top;
        top=newNode;
    }
    //pop en üstteki kaydı çıkarır O(1)
    public CancellationRecord pop(){
        if(top== null){
            return null;
        }
        CancellationRecord removed=top.record;
        top= top.next;
        return removed;
    }
    // peek record'u çıkarmadan bakar
    public CancellationRecord peek(){
        return top == null? null: top.record;
    }
    // kayıtları yazdırır
    public void printStack(){
        if(top==null){
            System.out.println("iptal edilme kaydı bulunamadı");
            return;
        }
        for(Node current=top; current!=null; current=current.next){
            System.out.println(current.record);
        }
    }
}

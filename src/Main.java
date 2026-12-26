//main programın başladığı sınıftır testleri çalıştırır
public class Main {
    public static void main(String[]args){
        testTask1();
        testTask2();
        testTask3();
        testTask4();
    }
    private static void testTask1(){
        //task1'de bilet ekler, siler ,arar ve yazdırır
        TicketList list= new TicketList();
        System.out.println("≈≈≈≈≈ BİLET REZERVASYON LİSTESİ ≈≈≈≈≈");
        list.addTicket(new Ticket(1001,"esra demir","harry potter","C1","19:00"));
        list.addTicket(new Ticket(1002,"asaf deniz","aile arasında 2","D4","12:45"));
        list.addTicket(new Ticket(1003,"ferhunde güven","babamın kemanı","A1","18:00"));
        list.addTicket(new Ticket(1004,"miray çakır","avengers:doomsday","A5","21:00"));
        list.addTicket(new Ticket(1005,"fırat ışık","yüzüklerin efendisi","E21","16:30"));

        System.out.println("\n5 bilet ekledikten sonra :");
        list.printList();
        System.out.println("\n1003 numaralı bilet silindikten sonra :"+ (list.removeTicket(1003)?"silindi" : "bulunamadı"));
        System.out.println("\n1004 numaralı bilet aranıyor : "+ list.findTicket(1004));
        System.out.println("\nson liste:");
        list.printList();

    }
    //task2: 8 tane istek ekler 3 tanesini yazdırır
    private static void testTask2(){
        SeatQueue queue=new SeatQueue();
        System.out.println("\n≈≈≈≈≈ İSTENEN KOLTUK SIRASI ≈≈≈≈≈");
        queue.enqueue(new SeatRequest(111,"babam ve oğlum","mihra burçluköse"));
        queue.enqueue(new SeatRequest(222,"vizontele","deniz arslan"));
        queue.enqueue(new SeatRequest(333,"dağ 2","mert demirtepe"));
        queue.enqueue(new SeatRequest(444,"dedemin insanları","beray demir"));
        queue.enqueue(new SeatRequest(555,"hükümet kadın","sinem yazgan"));
        queue.enqueue(new SeatRequest(666,"kader","ece polat"));
        queue.enqueue(new SeatRequest(777,"mavi boncuk","burak koç"));
        queue.enqueue(new SeatRequest(888,"vizontele","selin öztürk"));

        for(int i=0; i<3; i++){
            System.out.println("işlendi:"+ queue.dequeue());
        }
        System.out.println("\nkalan sıra ("+ queue.size() +" istek):");
        queue.printQueue();
    }
    //task 3: 3 tane bileti iptal ekler , 2 tane çıkarır
    private static void testTask3(){
        CancellationStack stack=new CancellationStack();
        System.out.println("\n≈≈≈≈≈ İPTAL EDİLEN BİLETLER ≈≈≈≈≈");
        stack.push(new CancellationRecord(1001,"esra demir",System.currentTimeMillis()));
        stack.push(new CancellationRecord(1002,"asaf bozkurt",System.currentTimeMillis()));
        stack.push(new CancellationRecord(1004,"miray çakır",System.currentTimeMillis()));
        stack.push(new CancellationRecord(1005,"fırat ışık",System.currentTimeMillis()));
        stack.push(new CancellationRecord(1006,"can aydın",System.currentTimeMillis()));

        System.out.println("çıkarıldı: "+ stack.pop());
        System.out.println("çıkarıldı: "+ stack.pop());
        System.out.println("\nkalan stack:");
        stack.printStack();
    }
    //task4: tüm sistem, sıralama ve ek özellikler
    private static void testTask4(){
        CinemaSystem cinema=new CinemaSystem();
        System.out.println("\n≈≈≈≈≈ SİNEMA SİSTEMİ ≈≈≈≈≈");
        String m="mavi boncuk", o="ölü ozanlar derneği", r="marslı";

        cinema.addTicket(new Ticket(2001,"derin bozok",m,"A1","21:15"));
        cinema.addTicket(new Ticket(2002,"defne barutçu",o,"A1","14:30"));
        cinema.addTicket(new Ticket(2003,"yalı aras",r,"A1","14:00"));
        cinema.addTicket(new Ticket(2004,"sıla seyhan",m,"A2","21:15"));
        cinema.addTicket(new Ticket(2005,"elif şafak",o,"A2","14:30"));
        cinema.addTicket(new Ticket(2006,"nazım hikmet",r,"A2","14:00"));
        cinema.addTicket(new Ticket(2007,"eylül öztürk",m,"B1","21:15"));
        cinema.addTicket(new Ticket(2008,"ece polat",o,"B1","14:30"));
        cinema.addTicket(new Ticket(2009,"rahmi koç",r,"B1","14:00"));
        cinema.addTicket(new Ticket(2010,"selin uzunlar",m,"B2","21:15"));

        cinema.addSeatRequest(new SeatRequest(1,m,"emre cebeci"));
        cinema.addSeatRequest(new SeatRequest(2,o,"şeyma subaşı"));
        cinema.addSeatRequest(new SeatRequest(3,r,"gökhan türkmen"));
        cinema.addSeatRequest(new SeatRequest(4,m,"nazlı yöney"));
        cinema.addSeatRequest(new SeatRequest(5,o,"mehmet esendal"));

        cinema.addCancellationRecord(new CancellationRecord(1900,"oya kurt",System.currentTimeMillis()));
        cinema.addCancellationRecord(new CancellationRecord(1901,"ege tan",System.currentTimeMillis()));

        for(int i=0; i<4; i++){
            cinema.processWaitingCustomer();
        }
        cinema.printSystemState();
        cinema.printSortedByShowTime();

        //ek özellik: akıllı ipatl ve koltuk haritası
        System.out.println("\n≈≈≈≈≈ akıllı iptal ve koltuk haritası ≈≈≈≈≈");
        cinema.printSeatMap(o);
        cinema.cancelTicket(2002);
        cinema.cancelTicket(2005);
        cinema.printSeatMap(o);
    }
}
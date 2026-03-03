class TicketReservation {

    static class Ticket {
        int id;
        String name;
        Ticket next;

        Ticket(int id,String name){
            this.id=id;
            this.name=name;
        }
    }

    Ticket head=null;

    public void add(int id,String name){
        Ticket t=new Ticket(id,name);
        if(head==null){
            head=t;
            t.next=head;
            return;
        }
        Ticket temp=head;
        while(temp.next!=head)
            temp=temp.next;
        temp.next=t;
        t.next=head;
    }

    public void display(){
        if(head==null) return;
        Ticket t=head;
        do{
            System.out.println(t.id+" "+t.name);
            t=t.next;
        }while(t!=head);
    }

    public static void main(String[] args){
        TicketReservation tr=new TicketReservation();
        tr.add(1,"Aman");
        tr.add(2,"Riya");
        tr.display();
    }
}

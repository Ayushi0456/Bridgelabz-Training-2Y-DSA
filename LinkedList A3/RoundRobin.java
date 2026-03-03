class RoundRobin {

    static class Process {
        int id, burst;
        Process next;

        Process(int id,int burst){
            this.id=id;
            this.burst=burst;
        }
    }

    Process head=null;

    public void add(int id,int burst){
        Process p=new Process(id,burst);
        if(head==null){
            head=p;
            p.next=head;
            return;
        }
        Process t=head;
        while(t.next!=head)
            t=t.next;
        t.next=p;
        p.next=head;
    }

    public void display(){
        if(head==null) return;
        Process t=head;
        do{
            System.out.println("P"+t.id+" Burst:"+t.burst);
            t=t.next;
        }while(t!=head);
    }

    public static void main(String[] args){
        RoundRobin rr=new RoundRobin();
        rr.add(1,10);
        rr.add(2,5);
        rr.display();
    }
}
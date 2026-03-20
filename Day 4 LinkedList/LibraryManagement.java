class LibraryManagement {

    static class Book {
        int id;
        String title, author;
        Book next, prev;

        Book(int id,String title,String author){
            this.id=id;
            this.title=title;
            this.author=author;
        }
    }

    Book head=null, tail=null;

    public void add(int id,String t,String a){
        Book b=new Book(id,t,a);
        if(head==null) head=tail=b;
        else{
            tail.next=b;
            b.prev=tail;
            tail=b;
        }
    }

    public void displayForward(){
        Book t=head;
        while(t!=null){
            System.out.println(t.id+" "+t.title);
            t=t.next;
        }
    }

    public static void main(String[] args){
        LibraryManagement lm=new LibraryManagement();
        lm.add(1,"Java","James");
        lm.add(2,"DSA","Mark");
        lm.displayForward();
    }
}

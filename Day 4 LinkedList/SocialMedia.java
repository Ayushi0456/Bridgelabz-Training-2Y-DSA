class SocialMedia {

    static class User {
        int id;
        String name;
        User next;

        User(int id,String name){
            this.id=id;
            this.name=name;
        }
    }

    User head=null;

    public void addUser(int id,String name){
        User u=new User(id,name);
        u.next=head;
        head=u;
    }

    public void display(){
        User t=head;
        while(t!=null){
            System.out.println(t.id+" "+t.name);
            t=t.next;
        }
    }

    public static void main(String[] args){
        SocialMedia sm=new SocialMedia();
        sm.addUser(1,"Aman");
        sm.addUser(2,"Riya");
        sm.display();
    }
}
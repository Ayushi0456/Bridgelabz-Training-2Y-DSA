class TextEditor {

    static class State {
        String text;
        State next, prev;

        State(String text){
            this.text=text;
        }
    }

    State current=null;

    public void addState(String text){
        State s=new State(text);
        if(current!=null){
            current.next=s;
            s.prev=current;
        }
        current=s;
    }

    public void undo(){
        if(current!=null && current.prev!=null)
            current=current.prev;
    }

    public void redo(){
        if(current!=null && current.next!=null)
            current=current.next;
    }

    public void display(){
        if(current!=null)
            System.out.println("Current Text: "+current.text);
    }

    public static void main(String[] args){
        TextEditor te=new TextEditor();
        te.addState("Hello");
        te.addState("Hello World");
        te.undo();
        te.display();
    }
}

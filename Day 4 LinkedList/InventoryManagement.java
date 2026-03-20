class InventoryManagement {

    static class Item {
        int id, qty;
        String name;
        double price;
        Item next;

        Item(int id, String name, int qty, double price) {
            this.id=id; this.name=name;
            this.qty=qty; this.price=price;
        }
    }

    Item head = null;

    public void add(int id,String name,int qty,double price){
        Item i = new Item(id,name,qty,price);
        i.next = head;
        head = i;
    }

    public void totalValue(){
        double sum=0;
        Item t=head;
        while(t!=null){
            sum+=t.qty*t.price;
            t=t.next;
        }
        System.out.println("Total Inventory Value: "+sum);
    }

    public static void main(String[] args){
        InventoryManagement im=new InventoryManagement();
        im.add(1,"Pen",10,5);
        im.add(2,"Book",5,50);
        im.totalValue();
    }
}

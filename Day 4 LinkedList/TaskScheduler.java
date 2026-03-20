class TaskScheduler {

    static class Task {
        int id;
        String name;
        Task next;

        Task(int id, String name) {
            this.id = id;
            this.name = name;
        }
    }

    Task head = null;

    public void add(int id, String name) {
        Task t = new Task(id, name);

        if (head == null) {
            head = t;
            t.next = head;
            return;
        }

        Task temp = head;
        while (temp.next != head)
            temp = temp.next;

        temp.next = t;
        t.next = head;
    }

    public void display() {
        if (head == null) return;

        Task temp = head;
        do {
            System.out.println(temp.id + " - " + temp.name);
            temp = temp.next;
        } while (temp != head);
    }

    public static void main(String[] args) {
        TaskScheduler ts = new TaskScheduler();
        ts.add(1,"Task A");
        ts.add(2,"Task B");
        ts.display();
    }
}
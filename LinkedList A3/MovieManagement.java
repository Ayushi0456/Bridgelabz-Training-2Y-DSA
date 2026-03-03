class MovieManagement {

    static class Movie {
        String title, director;
        int year;
        double rating;
        Movie next, prev;

        Movie(String title, String director, int year, double rating) {
            this.title = title;
            this.director = director;
            this.year = year;
            this.rating = rating;
        }
    }

    Movie head = null, tail = null;

    public void addAtEnd(String t, String d, int y, double r) {
        Movie m = new Movie(t, d, y, r);
        if (head == null) head = tail = m;
        else {
            tail.next = m;
            m.prev = tail;
            tail = m;
        }
    }

    public void removeByTitle(String title) {
        Movie temp = head;
        while (temp != null && !temp.title.equals(title))
            temp = temp.next;

        if (temp == null) return;

        if (temp.prev != null) temp.prev.next = temp.next;
        else head = temp.next;

        if (temp.next != null) temp.next.prev = temp.prev;
        else tail = temp.prev;
    }

    public void displayForward() {
        Movie temp = head;
        while (temp != null) {
            System.out.println(temp.title + " - " + temp.rating);
            temp = temp.next;
        }
    }

    public void displayReverse() {
        Movie temp = tail;
        while (temp != null) {
            System.out.println(temp.title + " - " + temp.rating);
            temp = temp.prev;
        }
    }

    public static void main(String[] args) {
        MovieManagement m = new MovieManagement();
        m.addAtEnd("Inception","Nolan",2010,9.0);
        m.addAtEnd("Interstellar","Nolan",2014,9.2);

        m.displayForward();
        System.out.println("Reverse:");
        m.displayReverse();
    }
}

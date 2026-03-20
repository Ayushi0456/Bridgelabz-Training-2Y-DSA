class StudentManagement {

    static class Student {
        int rollNo;
        String name;
        int age;
        String grade;
        Student next;

        Student(int rollNo, String name, int age, String grade) {
            this.rollNo = rollNo;
            this.name = name;
            this.age = age;
            this.grade = grade;
            this.next = null;
        }
    }

    Student head = null;

    public void addAtBeginning(int rollNo, String name, int age, String grade) {
        Student newStudent = new Student(rollNo, name, age, grade);
        newStudent.next = head;
        head = newStudent;
    }

    public void addAtEnd(int rollNo, String name, int age, String grade) {
        Student newStudent = new Student(rollNo, name, age, grade);

        if (head == null) {
            head = newStudent;
            return;
        }

        Student temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newStudent;
    }

    public void addAtPosition(int position, int rollNo, String name, int age, String grade) {
        if (position == 1) {
            addAtBeginning(rollNo, name, age, grade);
            return;
        }

        Student newStudent = new Student(rollNo, name, age, grade);
        Student temp = head;

        for (int i = 1; temp != null && i < position - 1; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Invalid Position");
            return;
        }

        newStudent.next = temp.next;
        temp.next = newStudent;
    }

    public void deleteByRoll(int rollNo) {

        if (head == null) return;

        if (head.rollNo == rollNo) {
            head = head.next;
            return;
        }

        Student temp = head;

        while (temp.next != null && temp.next.rollNo != rollNo) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Student not found");
            return;
        }

        temp.next = temp.next.next;
    }

    public void search(int rollNo) {
        Student temp = head;

        while (temp != null) {
            if (temp.rollNo == rollNo) {
                System.out.println("Found: " + temp.name + " Grade: " + temp.grade);
                return;
            }
            temp = temp.next;
        }

        System.out.println("Student not found");
    }

    public void updateGrade(int rollNo, String newGrade) {
        Student temp = head;

        while (temp != null) {
            if (temp.rollNo == rollNo) {
                temp.grade = newGrade;
                System.out.println("Grade Updated");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Student not found");
    }

    public void display() {
        Student temp = head;

        while (temp != null) {
            System.out.println("Roll: " + temp.rollNo +
                    ", Name: " + temp.name +
                    ", Age: " + temp.age +
                    ", Grade: " + temp.grade);
            temp = temp.next;
        }
    }
    public static void main(String[] args) {

        StudentManagement list = new StudentManagement();

        list.addAtEnd(1, "Aman", 20, "A");
        list.addAtEnd(2, "Riya", 21, "B");
        list.addAtBeginning(3, "Karan", 19, "A+");
        list.addAtPosition(2, 4, "Sneha", 22, "B+");

        System.out.println("Student Records:");
        list.display();

        list.search(2);
        list.updateGrade(2, "A+");

        list.deleteByRoll(1);

        System.out.println("\nAfter Deletion:");
        list.display();
    }
}